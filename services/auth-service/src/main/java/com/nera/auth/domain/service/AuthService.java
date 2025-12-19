package com.nera.auth.domain.service;

import com.nera.auth.api.dto.*;
import com.nera.auth.domain.enums.Role;
import com.nera.auth.domain.model.Company;
import com.nera.auth.domain.model.Session;
import com.nera.auth.domain.model.User;
import com.nera.auth.infrastructure.persistence.CompanyRepository;
import com.nera.auth.infrastructure.persistence.SessionRepository;
import com.nera.auth.infrastructure.persistence.UserRepository;
import com.nera.auth.infrastructure.security.JwtService;
import com.nera.auth.infrastructure.security.PasswordService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import io.jsonwebtoken.Claims;
import org.jboss.logging.Logger;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@ApplicationScoped
public class AuthService {

    private static final Logger LOG = Logger.getLogger(AuthService.class);

    @Inject
    UserRepository userRepository;

    @Inject
    CompanyRepository companyRepository;

    @Inject
    SessionRepository sessionRepository;

    @Inject
    PasswordService passwordService;

    @Inject
    JwtService jwtService;

    @Transactional
    public RegisterResponse register(RegisterRequest request) throws Exception {
        LOG.infof("Attempting to register user: %s", request.getEmail());

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new Exception("Email already registered");
        }

        Optional<Company> existingCompany = companyRepository.findByName(request.getCompanyName());
        Company company;

        if (existingCompany.isPresent()) {
            company = existingCompany.get();
        } else {
            company = Company.builder()
                    .name(request.getCompanyName())
                    .active(true)
                    .build();
            companyRepository.persist(company);
        }

        String hashedPassword = passwordService.hashPassword(request.getPassword());

        User user = User.builder()
                .email(request.getEmail())
                .password(hashedPassword)
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .company(company)
                .role(Role.EMPLOYEE)
                .active(true)
                .apiKey(generateApiKey())
                .build();

        userRepository.persist(user);

        String token = jwtService.generateToken(user);

        return RegisterResponse.builder()
                .id(user.getId().toString())
                .email(user.getEmail())
                .companyId(company.getId().toString())
                .token(token)
                .build();
    }

    @Transactional
    public RegisterResponse createManager(RegisterRequest request) throws Exception {
        LOG.infof("Admin attempting to create manager: %s", request.getEmail());

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new Exception("Email already registered");
        }

        Optional<Company> existingCompany = companyRepository.findByName(request.getCompanyName());
        Company company;
        if (existingCompany.isPresent()) {
            company = existingCompany.get();
        } else {
            company = Company.builder()
                    .name(request.getCompanyName())
                    .active(true)
                    .build();
            companyRepository.persist(company);
        }

        String hashedPassword = passwordService.hashPassword(request.getPassword());

        User user = User.builder()
                .email(request.getEmail())
                .password(hashedPassword)
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .company(company)
                .role(Role.COMPANY_MANAGER)
                .active(true)
                .apiKey(generateApiKey())
                .build();

        userRepository.persist(user);

        String token = jwtService.generateToken(user);

        return RegisterResponse.builder()
                .id(user.getId().toString())
                .email(user.getEmail())
                .companyId(company.getId().toString())
                .token(token)
                .build();
    }

    @Transactional
    public LoginResponse login(LoginRequest request, String userAgent, String ipAddress) throws Exception {
        Optional<User> userOptional = userRepository.findByEmailAndActive(request.getEmail(), true);

        if (userOptional.isEmpty()) {
            throw new Exception("Invalid credentials");
        }

        User user = userOptional.get();

        if (!passwordService.verifyPassword(request.getPassword(), user.getPassword())) {
            throw new Exception("Invalid credentials");
        }

        user.setLastLogin(LocalDateTime.now());
        userRepository.persist(user);

        String accessToken = jwtService.generateToken(user);
        String refreshToken = jwtService.generateRefreshToken(user);

        Session session = Session.builder()
                .user(user)
                .company(user.getCompany())
                .refreshToken(refreshToken)
                .userAgent(userAgent)
                .ipAddress(ipAddress)
                .expiresAt(LocalDateTime.now().plusDays(1))
                .active(true)
                .build();

        sessionRepository.persist(session);

        return LoginResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .user(mapToUserDto(user))
                .build();
    }

    public ValidateResponse validate(String token) {
        try {
            Claims claims = jwtService.validateToken(token);
            return ValidateResponse.builder()
                    .valid(true)
                    .userId(claims.getSubject())
                    .role(claims.get("role", String.class))
                    .companyId(String.valueOf(claims.get("companyId")))
                    .build();
        } catch (Exception e) {
            return ValidateResponse.builder()
                    .valid(false)
                    .error(e.getMessage())
                    .build();
        }
    }

    public ApiKeyValidateResponse validateApiKey(String apiKey) {
        Optional<User> userOptional = userRepository.findByApiKey(apiKey);
        if (userOptional.isEmpty() || !userOptional.get().getActive()) {
            return ApiKeyValidateResponse.builder()
                    .valid(false)
                    .error("Invalid or expired API key")
                    .build();
        }
        User user = userOptional.get();
        return ApiKeyValidateResponse.builder()
                .valid(true)
                .deviceId(UUID.randomUUID().toString())
                .companyId(user.getCompany().getId().toString())
                .build();
    }

    @Transactional
    public LoginResponse refreshToken(String refreshToken) throws Exception {
        Optional<Session> sessionOptional = sessionRepository.findActiveByRefreshToken(refreshToken);
        if (sessionOptional.isEmpty()) {
            throw new Exception("Invalid refresh token");
        }
        Session session = sessionOptional.get();
        if (session.getExpiresAt().isBefore(LocalDateTime.now())) {
            session.setActive(false);
            sessionRepository.persist(session);
            throw new Exception("Refresh token expired");
        }
        User user = session.getUser();
        String newAccessToken = jwtService.generateToken(user);
        String newRefreshToken = jwtService.generateRefreshToken(user);
        session.setRefreshToken(newRefreshToken);
        session.setExpiresAt(LocalDateTime.now().plusDays(1));
        sessionRepository.persist(session);
        return LoginResponse.builder()
                .accessToken(newAccessToken)
                .refreshToken(newRefreshToken)
                .user(mapToUserDto(user))
                .build();
    }

    public UserDto getUserProfile(String token) throws Exception {
        Claims claims = jwtService.validateToken(token);
        String userId = claims.getSubject();
        Optional<User> userOptional = userRepository.findByIdOptional(Long.parseLong(userId));
        if (userOptional.isEmpty()) {
            throw new Exception("User not found");
        }
        return mapToUserDto(userOptional.get());
    }

    public AdminSummaryResponse getAdminSummary() {
        long companiesCount = companyRepository.count();
        long managersCount = userRepository.count("role", Role.COMPANY_MANAGER);

        // Fetch 5 most recent managers as activities
        java.util.List<User> recentManagers = userRepository.findRecentByRole(Role.COMPANY_MANAGER, 5);
        java.util.List<AdminSummaryResponse.Activity> activities = recentManagers.stream()
                .map(u -> new AdminSummaryResponse.Activity(
                        u.getCompany().getName(),
                        u.getFullName(),
                        u.getActive() ? "Actif" : "Inactif",
                        formatTimeAgo(u.getCreatedAt())))
                .collect(java.util.stream.Collectors.toList());

        return AdminSummaryResponse.builder()
                .companiesCount(companiesCount)
                .managersCount(managersCount)
                .recentActivities(activities)
                .build();
    }

    private String formatTimeAgo(LocalDateTime dateTime) {
        if (dateTime == null)
            return "N/A";
        java.time.Duration duration = java.time.Duration.between(dateTime, LocalDateTime.now());
        long seconds = duration.getSeconds();
        if (seconds < 60)
            return "À l'instant";
        long minutes = seconds / 60;
        if (minutes < 60)
            return "Il y a " + minutes + "m";
        long hours = minutes / 60;
        if (hours < 24)
            return "Il y a " + hours + "h";
        long days = hours / 24;
        return "Il y a " + days + "j";
    }

    public UserDto mapToUserDto(User user) {
        return UserDto.builder()
                .id(user.getId().toString())
                .email(user.getEmail())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .fullName(user.getFullName())
                .companyId(user.getCompany().getId().toString())
                .companyName(user.getCompany().getName())
                .role(user.getRole())
                .apiKey(user.getApiKey())
                .active(user.getActive())
                .createdAt(user.getCreatedAt())
                .lastLogin(user.getLastLogin())
                .build();
    }

    private String generateApiKey() {
        return "nera-key-" + UUID.randomUUID().toString();
    }
}
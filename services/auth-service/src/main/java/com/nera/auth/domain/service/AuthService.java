package com.nera.auth.domain.service;

import com.nera.auth.api.dto.*;
import com.nera.auth.domain.enums.Role;
import com. nera.auth.domain.model.Company;
import com.nera. auth.domain.model.Session;
import com.nera. auth.domain.model.User;
import com.nera.auth.infrastructure.persistence.CompanyRepository;
import com.nera.auth.infrastructure.persistence. SessionRepository;
import com.nera.auth.infrastructure.persistence.UserRepository;
import com.nera.auth.infrastructure.security.JwtService;
import com.nera.auth.infrastructure.security. PasswordService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject. Inject;
import jakarta.transaction.Transactional;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.security.SignatureException;
import org.jboss.logging.Logger;

import java.time.LocalDateTime;
import java.util. Optional;
import java.util.UUID;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import javax.crypto.SecretKey;
import io.jsonwebtoken.Jws;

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
        LOG.infof("Attempting to register user:  %s", request.getEmail());

        // Check if user already exists
        if (userRepository.existsByEmail(request.getEmail())) {
            LOG.warnf("User already exists: %s", request.getEmail());
            throw new Exception("Email already registered");
        }

        // Create or get company
        Optional<Company> existingCompany = companyRepository. findByName(request.getCompanyName());
        Company company;

        if (existingCompany.isPresent()) {
            company = existingCompany.get();
        } else {
            company = Company.builder()
                    .name(request.getCompanyName())
                    .active(true)
                    .build();
            companyRepository.persist(company);
            LOG.infof("Company created: %s", request.getCompanyName());
        }

        // Hash password
        String hashedPassword = passwordService.hashPassword(request. getPassword());

        // Create user
        User user = User.builder()
                .email(request.getEmail())
                .password(hashedPassword)
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .company(company)
                .role(Role.USER)
                .active(true)
                .apiKey(generateApiKey())
                .build();

        userRepository.persist(user);
        LOG.infof("User registered successfully: %s", user.getId());

        // Generate token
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
        LOG.infof("Login attempt for user: %s", request.getEmail());

        // Find user
        Optional<User> userOptional = userRepository.findByEmailAndActive(request.getEmail(), true);

        if (userOptional.isEmpty()) {
            LOG.warnf("User not found or inactive: %s", request.getEmail());
            throw new Exception("Invalid credentials");
        }

        User user = userOptional.get();

        // Verify password
        if (!passwordService. verifyPassword(request.getPassword(), user.getPassword())) {
            LOG.warnf("Invalid password for user: %s", request.getEmail());
            throw new Exception("Invalid credentials");
        }

        // Update last login
        user.setLastLogin(LocalDateTime.now());
        userRepository.persist(user);

        // Generate tokens
        String accessToken = jwtService.generateToken(user);
        String refreshToken = jwtService.generateRefreshToken(user);

        // Create session
        Session session = Session. builder()
                .user(user)
                .company(user.getCompany())
                .refreshToken(refreshToken)
                .userAgent(userAgent)
                .ipAddress(ipAddress)
                .expiresAt(LocalDateTime.now().plusDays(1))
                .active(true)
                .build();

        sessionRepository.persist(session);

        LOG.infof("User logged in successfully: %s", user.getId());

        UserDto userDto = mapToUserDto(user);

        return LoginResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .user(userDto)
                .build();
    }

    public ValidateResponse validate(String token) {
        try {
            Claims claims = jwtService.validateToken(token);
            
            String userId = claims.getSubject();
            String email = claims.get("email", String.class);
            String role = claims.get("role", String.class);
            String companyId = String.valueOf(claims.get("companyId"));

            return ValidateResponse.builder()
                    .valid(true)
                    .userId(userId)
                    .role(role)
                    .companyId(companyId)
                    .build();
        } catch (ExpiredJwtException e) {
             LOG.warnf("Token expired: %s", e.getMessage());
             return ValidateResponse.builder()
                     .valid(false)
                     .error("Token expired")
                     .build();
        } catch (SignatureException e) {
            LOG.warnf("Invalid token signature: %s", e.getMessage());
            return ValidateResponse.builder()
                    .valid(false)
                    .error("Invalid token signature")
                    .build();
        } catch (Exception e) {
            LOG.errorf("Token validation failed: %s", e.getMessage());
            return ValidateResponse.builder()
                    .valid(false)
                    .error("Invalid token")
                    .build();
        }
    }


    public ApiKeyValidateResponse validateApiKey(String apiKey) {
        try {
            Optional<User> userOptional = userRepository.findByApiKey(apiKey);

            if (userOptional. isEmpty()) {
                LOG.warnf("Invalid API key");
                return ApiKeyValidateResponse.builder()
                        .valid(false)
                        .error("Invalid or expired API key")
                        . build();
            }

            User user = userOptional. get();

            if (!user.getActive()) {
                LOG.warnf("User is inactive: %s", user.getId());
                return ApiKeyValidateResponse.builder()
                        . valid(false)
                        . error("Invalid or expired API key")
                        . build();
            }

            LOG.infof("API key validated for user: %s", user.getId());

            return ApiKeyValidateResponse.builder()
                    .valid(true)
                    .deviceId(UUID.randomUUID().toString())
                    .companyId(user.getCompany().getId().toString())
                    .build();
        } catch (Exception e) {
            LOG.errorf("API key validation failed: %s", e.getMessage());
            return ApiKeyValidateResponse.builder()
                    .valid(false)
                    .error("Invalid or expired API key")
                    .build();
        }
    }

    @Transactional
    public LoginResponse refreshToken(String refreshToken) throws Exception {
        LOG.infof("Attempting to refresh token");

        Optional<Session> sessionOptional = sessionRepository.findActiveByRefreshToken(refreshToken);

        if (sessionOptional. isEmpty()) {
            LOG.warnf("Invalid refresh token");
            throw new Exception("Invalid refresh token");
        }

        Session session = sessionOptional. get();

        // Check if session is expired
        if (session.getExpiresAt().isBefore(LocalDateTime.now())) {
            session.setActive(false);
            sessionRepository.persist(session);
            LOG.warnf("Refresh token expired");
            throw new Exception("Refresh token expired");
        }

        User user = session.getUser();

        // Generate new tokens
        String newAccessToken = jwtService.generateToken(user);
        String newRefreshToken = jwtService.generateRefreshToken(user);

        // Update session
        session.setRefreshToken(newRefreshToken);
        session.setExpiresAt(LocalDateTime.now().plusDays(1));
        sessionRepository.persist(session);

        LOG.infof("Token refreshed for user: %s", user.getId());

        UserDto userDto = mapToUserDto(user);

        return LoginResponse.builder()
                .accessToken(newAccessToken)
                .refreshToken(newRefreshToken)
                .user(userDto)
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
                .active(user.getActive())
                .createdAt(user.getCreatedAt())
                .lastLogin(user.getLastLogin())
                .build();
    }

    private String generateApiKey() {
        return "nera-key-" + UUID.randomUUID().toString();
    }
}
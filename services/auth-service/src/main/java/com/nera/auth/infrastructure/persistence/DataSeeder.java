package com.nera.auth.infrastructure.persistence;

import com.nera.auth.domain.enums.Role;
import com.nera.auth.domain.model.Company;
import com.nera.auth.domain.model.User;
import com.nera.auth.infrastructure.security.PasswordService;
import io.quarkus.runtime.Startup;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.jboss.logging.Logger;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@ApplicationScoped
public class DataSeeder {

    private static final Logger LOG = Logger.getLogger(DataSeeder.class);

    @Inject
    UserRepository userRepository;

    @Inject
    CompanyRepository companyRepository;

    @Inject
    PasswordService passwordService;

    @Startup
    @Transactional
    public void seed() {
        LOG.info("🌱 Checking database seeding...");

        // 1. Seed Company
        String companyName = "NERA Corp";
        Optional<Company> companyOpt = companyRepository.findByName(companyName);
        Company company;
        if (companyOpt.isEmpty()) {
            LOG.info("🌱 Seeding initial company: " + companyName);
            company = Company.builder()
                    .name(companyName)
                    .active(true)
                    .build();
            companyRepository.persist(company);
        } else {
            company = companyOpt.get();
        }

        // 2. Seed Admin User
        String adminEmail = "admin@nera.com";
        Optional<User> userOpt = userRepository.findByEmail(adminEmail);

        String hashedPassword = passwordService.hashPassword("admin123");

        if (userOpt.isEmpty()) {
            LOG.info("🌱 Seeding initial admin user: " + adminEmail);
            User admin = User.builder()
                    .email(adminEmail)
                    .password(hashedPassword)
                    .firstName("Admin")
                    .lastName("Nera")
                    .company(company)
                    .role(Role.ADMIN)
                    .apiKey("nera-key-admin-master")
                    .active(true)
                    .build();
            userRepository.persist(admin);
            LOG.info("✅ Admin user seeded successfully (Password: admin123)");
        } else {
            User admin = userOpt.get();
            LOG.info("🌱 Admin user exists, updating password to ensure correctness...");
            admin.setPassword(hashedPassword);
            userRepository.persist(admin);
            LOG.info("✅ Admin password updated.");
        }
    }
}

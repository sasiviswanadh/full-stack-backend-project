package com.fsad.ps17.service;

import com.fsad.ps17.entity.*;
import com.fsad.ps17.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;

@Component
public class DatabaseSeeder implements CommandLineRunner {
    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final ContentRepository contentRepository;
    private final ResourceItemRepository resourceItemRepository;
    private final InitiativeRepository initiativeRepository;
    private final GuidanceRepository guidanceRepository;
    private final PasswordEncoder passwordEncoder;

    public DatabaseSeeder(RoleRepository roleRepository,
                          UserRepository userRepository,
                          ContentRepository contentRepository,
                          ResourceItemRepository resourceItemRepository,
                          InitiativeRepository initiativeRepository,
                          GuidanceRepository guidanceRepository,
                          PasswordEncoder passwordEncoder) {
        this.roleRepository = roleRepository;
        this.userRepository = userRepository;
        this.contentRepository = contentRepository;
        this.resourceItemRepository = resourceItemRepository;
        this.initiativeRepository = initiativeRepository;
        this.guidanceRepository = guidanceRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (roleRepository.count() == 0) {
            roleRepository.save(new Role("ROLE_ADMIN"));
            roleRepository.save(new Role("ROLE_FARMER"));
            roleRepository.save(new Role("ROLE_EXPERT"));
            roleRepository.save(new Role("ROLE_PUBLIC"));
        }

        if (!userRepository.existsByEmail("admin@fsad.com")) {
            User admin = new User("admin@fsad.com", passwordEncoder.encode("Admin123"), "FSAD Admin");
            Set<Role> adminRoles = new HashSet<>();
            roleRepository.findByName("ROLE_ADMIN").ifPresent(adminRoles::add);
            admin.setRoles(adminRoles);
            admin.setBio("Platform administrator for FSAD PS17.");
            userRepository.save(admin);
        }

        if (contentRepository.count() == 0) {
            Content intro = new Content();
            intro.setTitle("Importance of Farming in Society");
            intro.setBody("Farming sustains communities, preserves rural heritage, and creates economic opportunity.");
            intro.setAudience("Public");
            contentRepository.save(intro);
        }

        if (resourceItemRepository.count() == 0) {
            ResourceItem loanGuide = new ResourceItem();
            loanGuide.setTitle("Agriculture Sector Loan Guide");
            loanGuide.setDescription("Details on government-backed loans and subsidies for small and medium farmers.");
            loanGuide.setSector("Finance");
            resourceItemRepository.save(loanGuide);
        }

        if (initiativeRepository.count() == 0) {
            Initiative drip = new Initiative();
            drip.setName("Drip Irrigation Support");
            drip.setDescription("A program connecting farmers with efficient water management partners.");
            drip.setCategory("Water Management");
            initiativeRepository.save(drip);
        }

        if (guidanceRepository.count() == 0) {
            Guidance tip = new Guidance();
            tip.setTitle("Crop Rotation Best Practices");
            tip.setAdvice("Rotate crops seasonally to preserve soil health and maximize yield.");
            tip.setAuthor("Agricultural Expert");
            guidanceRepository.save(tip);
        }
    }
}

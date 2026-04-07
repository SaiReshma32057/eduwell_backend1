package com.eduwell.backendnew.config;

import com.eduwell.backendnew.entity.Program;
import com.eduwell.backendnew.entity.ResourceItem;
import com.eduwell.backendnew.entity.User;
import com.eduwell.backendnew.repository.ProgramRepository;
import com.eduwell.backendnew.repository.ResourceRepository;
import com.eduwell.backendnew.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class SeedDataConfig {

    @Bean
    CommandLineRunner seedData(UserRepository userRepository,
                               ProgramRepository programRepository,
                               ResourceRepository resourceRepository,
                               PasswordEncoder passwordEncoder) {
        return args -> {
            if (!userRepository.existsByEmail("student@eduwell.com")) {
                userRepository.save(new User(null, "Student User", "student@eduwell.com", passwordEncoder.encode("student123"), "student"));
            }

            if (!userRepository.existsByEmail("admin@eduwell.com")) {
                userRepository.save(new User(null, "Admin User", "admin@eduwell.com", passwordEncoder.encode("admin123"), "admin"));
            }

            if (programRepository.count() == 0) {
                programRepository.save(new Program(null, "30-Day Mindfulness Reset", "Mental Health", 30));
                programRepository.save(new Program(null, "Fitness Foundation Bootcamp", "Fitness", 21));
                programRepository.save(new Program(null, "Sleep Optimization Journey", "Sleep", 14));
            }

            if (resourceRepository.count() == 0) {
                resourceRepository.save(new ResourceItem(null, "Managing Exam Stress", "Mental Health", "article"));
                resourceRepository.save(new ResourceItem(null, "10-Minute Morning Yoga", "Fitness", "video"));
                resourceRepository.save(new ResourceItem(null, "Healthy Meal Prep for Students", "Nutrition", "pdf"));
                resourceRepository.save(new ResourceItem(null, "Better Sleep Habits", "Sleep Improvement", "article"));
            }
        };
    }
}

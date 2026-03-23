package com.example.shopapp.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.shopapp.model.Product;
import com.example.shopapp.model.Role;
import com.example.shopapp.model.User;
import com.example.shopapp.repository.ProductRepository;
import com.example.shopapp.repository.UserRepository;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(ProductRepository productRepository,
                               UserRepository userRepository,
                               PasswordEncoder passwordEncoder) {
        return args -> {

            if (!userRepository.existsByUsername("admin")) {
                User admin = new User();
                admin.setUsername("admin");
                admin.setPassword(passwordEncoder.encode("admin123"));
                admin.setFullName("Admin User");
                admin.setEmail("admin@example.com");
                admin.setProvider("local");
                admin.setRole(Role.ADMIN);
                userRepository.save(admin);
            }

            if (!userRepository.existsByUsername("user")) {
                User normalUser = new User();
                normalUser.setUsername("user");
                normalUser.setPassword(passwordEncoder.encode("user123"));
                normalUser.setFullName("Normal User");
                normalUser.setEmail("user@example.com");
                normalUser.setProvider("local");
                normalUser.setRole(Role.USER);
                userRepository.save(normalUser);
            }

            if (productRepository.count() == 0) {
                Product p1 = new Product();
                p1.setName("iPhone 15");
                p1.setDescription("Latest Apple smartphone");
                p1.setPrice(79999.0);
                p1.setImageUrl("https://via.placeholder.com/200");
                productRepository.save(p1);

                Product p2 = new Product();
                p2.setName("Samsung TV");
                p2.setDescription("Smart 4K TV");
                p2.setPrice(45999.0);
                p2.setImageUrl("https://via.placeholder.com/200");
                productRepository.save(p2);

                Product p3 = new Product();
                p3.setName("Laptop");
                p3.setDescription("High performance laptop");
                p3.setPrice(65000.0);
                p3.setImageUrl("https://via.placeholder.com/200");
                productRepository.save(p3);
            }
        };
    }
}
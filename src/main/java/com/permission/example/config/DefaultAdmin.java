package com.permission.example.config;

import com.permission.example.config.jwt.JwtService;
import com.permission.example.entity.Role;
import com.permission.example.entity.User;
import com.permission.example.repository.RoleRepository;
import com.permission.example.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class DefaultAdmin implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public DefaultAdmin(RoleRepository roleRepository, UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.roleRepository = roleRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    private final static String email = "raju@gmail.com";
    private final static String password = "raju@1234";

    @Override
    public void run(String... args) {
        if (!userRepository.existsByEmail(email)) {
            LocalDate date = LocalDate.now();

            Role role = new Role();
            role.setRoleName("ROLE_ADMIN");
            role.setIs_active(true);
            role.setIs_deleted(false);
            role.setGuardName("WEB");
            role.setCreatedAt(date);
            role.setUpdatedAt(null);
            roleRepository.save(role);

            User admin = new User();
            admin.setFullName("SUPER_ADMIN");
            admin.setEmail(email);
            admin.setPassword(passwordEncoder.encode(password));
            admin.setRole(role);
            admin.setIs_deleted(false);
            admin.setMobileNo("+91-1234567890");
            admin.setPwd(password);
            admin.setCreatedAt(date);
            admin.setUpdatedAt(null);
            admin.setAuthToken(jwtService.generateToken(email));
            userRepository.save(admin);
        }
    }
}

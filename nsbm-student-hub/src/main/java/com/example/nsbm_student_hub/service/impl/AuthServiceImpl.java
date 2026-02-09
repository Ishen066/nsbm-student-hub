package com.example.nsbm_student_hub.service.impl;

import com.example.nsbm_student_hub.dto.RegisterRequest;
import com.example.nsbm_student_hub.entity.User;
import com.example.nsbm_student_hub.repository.RoleRepository;
import com.example.nsbm_student_hub.repository.UserRepository;
import com.example.nsbm_student_hub.service.AuthService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.management.relation.Role;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthServiceImpl(UserRepository userRepository,
                           RoleRepository roleRepository,
                           PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void register(RegisterRequest request) {

        // Find role from DB
        Role role = roleRepository.findByName(request.getRole())
                .orElseThrow(() -> new RuntimeException("Role not found"));

        // Create new user
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(role); // type matches Role

        // Save user
        userRepository.save(user);
    }
}

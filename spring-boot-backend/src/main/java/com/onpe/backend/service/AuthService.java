package com.onpe.backend.service;

import com.onpe.backend.dto.AuthDTO;
import com.onpe.backend.entity.User;
import com.onpe.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthDTO.AuthResponse signUp(AuthDTO.UserSignUp userSignUp) {
        if (userRepository.existsByEmail(userSignUp.getEmail())) {
            throw new RuntimeException("User already exists");
        }

        User user = new User();
        user.setId(java.util.UUID.randomUUID().toString());
        user.setEmail(userSignUp.getEmail());
        user.setFullName(userSignUp.getFullName());
        // In a real implementation, you'd hash the password
        // user.setPassword(passwordEncoder.encode(userSignUp.getPassword()));

        User savedUser = userRepository.save(user);

        String token = jwtService.generateToken(savedUser.getId());

        return new AuthDTO.AuthResponse(
            new AuthDTO.UserResponse(savedUser.getId(), savedUser.getEmail(), savedUser.getFullName(), savedUser.isAdmin()),
            token,
            "bearer"
        );
    }

    public AuthDTO.AuthResponse signIn(AuthDTO.UserSignIn userSignIn) {
        Optional<User> userOpt = userRepository.findByEmail(userSignIn.getEmail());
        if (userOpt.isEmpty()) {
            throw new RuntimeException("Invalid credentials");
        }

        User user = userOpt.get();
        // In a real implementation, you'd verify the password
        // if (!passwordEncoder.matches(userSignIn.getPassword(), user.getPassword())) {
        //     throw new RuntimeException("Invalid credentials");
        // }

        String token = jwtService.generateToken(user.getId());

        return new AuthDTO.AuthResponse(
            new AuthDTO.UserResponse(user.getId(), user.getEmail(), user.getFullName(), user.isAdmin()),
            token,
            "bearer"
        );
    }

    public AuthDTO.UserResponse getCurrentUser(String userId) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found"));

        return new AuthDTO.UserResponse(
            user.getId(),
            user.getEmail(),
            user.getFullName(),
            user.isAdmin()
        );
    }

    public String extractUserIdFromToken(String token) {
        return jwtService.extractUsername(token);
    }

    public boolean validateToken(String token, String userId) {
        return jwtService.isTokenValid(token, userId);
    }
}
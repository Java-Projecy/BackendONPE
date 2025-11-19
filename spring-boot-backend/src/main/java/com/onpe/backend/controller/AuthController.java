package com.onpe.backend.controller;

import com.onpe.backend.dto.AuthDTO;
import com.onpe.backend.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<AuthDTO.AuthResponse> signUp(@RequestBody AuthDTO.UserSignUp userSignUp) {
        try {
            AuthDTO.AuthResponse response = authService.signUp(userSignUp);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping("/signin")
    public ResponseEntity<AuthDTO.AuthResponse> signIn(@RequestBody AuthDTO.UserSignIn userSignIn) {
        try {
            AuthDTO.AuthResponse response = authService.signIn(userSignIn);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping("/signout")
    public ResponseEntity<?> signOut() {
        // In JWT, signout is handled client-side by removing the token
        return ResponseEntity.ok().body(java.util.Map.of("message", "Sesión cerrada correctamente"));
    }

    @GetMapping("/me")
    public ResponseEntity<AuthDTO.UserResponse> getCurrentUser(Authentication authentication) {
        try {
            String userId = authentication.getName();
            AuthDTO.UserResponse user = authService.getCurrentUser(userId);
            return ResponseEntity.ok(user);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
}
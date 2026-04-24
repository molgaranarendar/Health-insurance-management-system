package com.healthinsurance.auth.service;

import com.healthinsurance.auth.dto.AuthRequest;
import com.healthinsurance.auth.dto.AuthResponse;
import com.healthinsurance.auth.dto.RegisterRequest;
import com.healthinsurance.auth.model.AppUser;
import com.healthinsurance.auth.repository.AppUserRepository;
import com.healthinsurance.auth.security.JwtService;
import io.jsonwebtoken.Claims;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final AppUserRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(AppUserRepository repository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public AuthResponse register(RegisterRequest request) {
        String role = request.getRole() == null || request.getRole().isBlank() ? "MEMBER" : request.getRole().toUpperCase();
        AppUser user = new AppUser(request.getUsername(), passwordEncoder.encode(request.getPassword()), role);
        repository.save(user);
        String token = jwtService.generateToken(user.getUsername(), user.getRole());
        return new AuthResponse(token, user.getUsername(), user.getRole());
    }

    public AuthResponse login(AuthRequest request) {
        AppUser user = repository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("Invalid username or password"));
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid username or password");
        }
        String token = jwtService.generateToken(user.getUsername(), user.getRole());
        return new AuthResponse(token, user.getUsername(), user.getRole());
    }

    public Map<String, Object> validate(String authHeader) {
        String token = authHeader.replace("Bearer ", "");
        Claims claims = jwtService.parseClaims(token);
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("valid", true);
        result.put("username", claims.getSubject());
        result.put("role", String.valueOf(claims.get("role")));
        return result;
    }
}

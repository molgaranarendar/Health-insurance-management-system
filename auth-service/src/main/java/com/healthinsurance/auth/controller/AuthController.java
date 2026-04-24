package com.healthinsurance.auth.controller;

import com.healthinsurance.auth.dto.AuthRequest;
import com.healthinsurance.auth.dto.AuthResponse;
import com.healthinsurance.auth.dto.RegisterRequest;
import com.healthinsurance.auth.service.AuthService;
import java.util.Map;
import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public AuthResponse register(@RequestBody RegisterRequest request) {
        return service.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest request) {
        return service.login(request);
    }

    @GetMapping("/validate")
    public Map<String, Object> validate(@RequestHeader(HttpHeaders.AUTHORIZATION) String authHeader) {
        return service.validate(authHeader);
    }
}

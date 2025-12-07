package com.mayank.demo.controller;

import com.mayank.demo.dto.JwtResponse;
import com.mayank.demo.dto.LoginRequest;
import com.mayank.demo.dto.RegisterRequest;
import com.mayank.demo.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public JwtResponse login(@RequestBody LoginRequest request) {
        return new JwtResponse(authService.login(request));
    }
}

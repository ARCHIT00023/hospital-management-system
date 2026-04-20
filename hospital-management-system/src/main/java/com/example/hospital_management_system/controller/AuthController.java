package com.example.hospital_management_system.controller;

import com.example.hospital_management_system.dto.AuthRequest;
import com.example.hospital_management_system.dto.AuthResponse;
import com.example.hospital_management_system.service.AuthService;

import org.springframework.web.bind.annotation.*;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService service;

    @PostMapping("/register")
    public String register(@RequestBody AuthRequest request) {
        return service.register(request);
    }

    @PostMapping("/login")
    public com.example.hospital_management_system.controller.AuthResponse login(@RequestBody AuthRequest request) {
        return service.login(request);
    }
}
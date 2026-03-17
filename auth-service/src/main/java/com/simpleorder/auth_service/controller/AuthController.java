package com.simpleorder.auth_service.controller;

import com.simpleorder.auth_service.dto.AuthRequest;
import com.simpleorder.auth_service.dto.AuthResponse;
import com.simpleorder.auth_service.entity.Address;
import com.simpleorder.auth_service.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;
    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody AuthRequest request){
        return ResponseEntity.ok(authService.register(request));
    }
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request){
        return ResponseEntity.ok(authService.login(request));
    }
    @PostMapping("/addAddress")
    public ResponseEntity<String> addAddress(@RequestBody Address address){
        authService.addAddress(address);
        return ResponseEntity.ok("Address saved!!");
    }
}

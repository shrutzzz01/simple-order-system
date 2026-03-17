package com.simpleorder.auth_service.service;

import com.simpleorder.auth_service.config.jwtFilter;
import com.simpleorder.auth_service.dto.*;
import com.simpleorder.auth_service.entity.Address;
import com.simpleorder.auth_service.entity.Role;
import com.simpleorder.auth_service.entity.User;
import com.simpleorder.auth_service.repository.AuthRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final AuthRepository authRepository;
    private final PasswordEncoder encoder;
    private final jwtFilter jwtFilter;
    public String register(AuthRequest request){
        if(authRepository.existsByUsername(request.username())){
            throw new RuntimeException("Username already taken");
        }
        User user=new User();
        user.setUsername(request.username());
        user.setPassword(encoder.encode(request.password()));
        Address address = new Address();
        address.setAddressLine1(request.address().getAddressLine1());
        address.setAddressLine2(request.address().getAddressLine2());
        address.setCity(request.address().getCity());
        address.setState(request.address().getState());
        address.setPinCode(request.address().getPinCode());
        user.setAddress(address);
        user.setRole(Role.USER);
        authRepository.save(user);
        return "User registered successfully";
    }
    public AuthResponse login(AuthRequest request){
        User user=authRepository.findByUsername(request.username()).orElseThrow(()-> new RuntimeException("User not found"));
        if(!encoder.matches(request.password(), user.getPassword())){
            throw new RuntimeException("Invalid Credentials");
        }
        String token=jwtFilter.generateToken(user.getUsername(), user.getRole().toString());
        return new AuthResponse(token);
    }
    @Transactional
    public void addAddress(Address address){
        String userName= SecurityContextHolder.getContext().getAuthentication().getName();
        User user=authRepository.findByUsername(userName).orElseThrow(()-> new RuntimeException("User not found"));
        user.setAddress(address);
        authRepository.save(user);
    }
}

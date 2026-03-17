package com.simpleorder.auth_service.dto;

import com.simpleorder.auth_service.entity.Address;

public record AuthRequest(
        String username,
        String password,
        Address address
) {}

package com.aiAppBuilder.account_service.account_service.dto.auth;

public record AuthResponse(
        String token,
        UserProfileResponse user
) {

}

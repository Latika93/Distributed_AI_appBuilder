package com.aiAppBuilder.account_service.account_service.mapper;

import com.aiAppBuilder.account_service.account_service.dto.auth.SignupRequest;
import com.aiAppBuilder.account_service.account_service.dto.auth.UserProfileResponse;
import com.aiAppBuilder.account_service.account_service.entity.User;
import com.aiAppBuilder.common_lib.common_lib.dto.UserDto;
import com.aiAppBuilder.common_lib.common_lib.security.JwtUserPrincipal;
import org.mapstruct.Mapper;

import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    User toEntity(SignupRequest signupRequest);

    @Mapping(source = "userId", target = "id")
    UserProfileResponse toUserProfileResponse(JwtUserPrincipal user);

    UserDto toUserDto(User user);

}

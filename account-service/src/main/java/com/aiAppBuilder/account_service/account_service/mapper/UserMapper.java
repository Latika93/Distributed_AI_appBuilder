package com.aiAppBuilder.account_service.account_service.mapper;

import com.aiAppBuilder.account_service.account_service.dto.auth.SignupRequest;
import com.aiAppBuilder.account_service.account_service.dto.auth.UserProfileResponse;
import com.aiAppBuilder.account_service.account_service.entity.User;
import com.aiAppBuilder.common_lib.common_lib.dto.UserDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    User toEntity(SignupRequest signupRequest);

    UserProfileResponse toUserProfileResponse(User user);

    UserDto toUserDto(User user);

}

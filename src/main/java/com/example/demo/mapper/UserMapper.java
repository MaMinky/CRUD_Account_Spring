package com.example.demo.mapper;

import com.example.demo.DTO.request.UserCreationRequest;
import com.example.demo.DTO.request.UserUpdateRequest;
import com.example.demo.DTO.response.UserResponse;
import com.example.demo.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toUser(UserCreationRequest request);
    void updateUser(UserUpdateRequest request, @MappingTarget User user);
    UserResponse toUserResponse(User user);
}

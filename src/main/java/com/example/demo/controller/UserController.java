package com.example.demo.controller;

import com.example.demo.DTO.request.ApiResponse;
import com.example.demo.DTO.request.UserCreationRequest;
import com.example.demo.DTO.request.UserUpdateRequest;
import com.example.demo.DTO.response.UserResponse;
import com.example.demo.entity.User;
import com.example.demo.services.UserService;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class UserController {
    UserService userService;

    @PostMapping
    ApiResponse<User> createUser(@RequestBody @Valid UserCreationRequest request) throws Exception {
        ApiResponse<User> apiResponse = new ApiResponse<>();

        apiResponse.setResult(userService.createUser(request));

        return apiResponse;
    }

    @GetMapping
    List<User> getAllUsers(){
        return userService.getUsers();
    }

    @GetMapping("/{userId}")
    UserResponse getUserId(@PathVariable("userId") String userId){

        return userService.getUserById(userId);
    }

    @PutMapping("/{userId}")
    ApiResponse<UserResponse> updateUserId(@PathVariable("userId") String userId, @RequestBody @Valid UserUpdateRequest request){
        return ApiResponse.<UserResponse>builder()
                .result(userService.updateUser(userId, request))
                .build();
    }

    @DeleteMapping("/{userId}")
    String deleteUserId(@PathVariable("userId") String userId){
        userService.deleteUserById(userId);
        return "Action success";
    }
}

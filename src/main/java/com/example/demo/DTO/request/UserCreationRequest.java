package com.example.demo.DTO.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserCreationRequest {
    @Size(min = 3, max = 50,message = "USER_INVALID")
    String username;
    @Size(min = 6,message = "PASSWORD_MISMATCH")
    @ToString.Exclude
    String password;
    String firstName;
    String lastName;
    LocalDate dob;
}

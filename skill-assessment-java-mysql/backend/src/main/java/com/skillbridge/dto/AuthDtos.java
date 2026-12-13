package com.skillbridge.dto;
import jakarta.validation.constraints.*;
public class AuthDtos {
 public record SignupRequest(@NotBlank String fullName,@Email @NotBlank String email,
   @NotBlank @Size(min=6) String password,@NotBlank @Pattern(regexp="CSE|CSM|CSD") String branch) {}
 public record LoginRequest(@Email @NotBlank String email,@NotBlank String password) {}
 public record AuthResponse(String token, Long userId, String fullName, String email, String branch) {}
}

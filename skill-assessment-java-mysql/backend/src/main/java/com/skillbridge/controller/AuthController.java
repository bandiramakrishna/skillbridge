package com.skillbridge.controller;

import com.skillbridge.dto.AuthDtos.*;
import com.skillbridge.model.AppUser;
import com.skillbridge.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.UUID;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
 private final UserRepository users; private final PasswordEncoder encoder;
 public AuthController(UserRepository users,PasswordEncoder encoder){this.users=users;this.encoder=encoder;}
 @PostMapping("/signup") public AuthResponse signup(@Valid @RequestBody SignupRequest r){
  String email=r.email().trim().toLowerCase();
  if(users.findByEmail(email).isPresent()) throw new ResponseStatusException(HttpStatus.CONFLICT,"Email is already registered");
  AppUser u=new AppUser();u.setFullName(r.fullName().trim());u.setEmail(email);
  u.setPasswordHash(encoder.encode(r.password()));u.setBranch(r.branch());u.setAuthToken(UUID.randomUUID().toString());
  users.save(u);return response(u);
 }
 @PostMapping("/login") public AuthResponse login(@Valid @RequestBody LoginRequest r){
  AppUser u=users.findByEmail(r.email().toLowerCase().trim()).orElseThrow(()->new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Invalid email or password"));
  if(!encoder.matches(r.password(),u.getPasswordHash()))throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Invalid email or password");
  u.setAuthToken(UUID.randomUUID().toString());users.save(u);return response(u);
 }
 private AuthResponse response(AppUser u){return new AuthResponse(u.getAuthToken(),u.getId(),u.getFullName(),u.getEmail(),u.getBranch());}
}

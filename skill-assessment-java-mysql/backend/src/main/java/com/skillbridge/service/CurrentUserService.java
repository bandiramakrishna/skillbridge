package com.skillbridge.service;
import com.skillbridge.model.AppUser;
import com.skillbridge.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
@Service
public class CurrentUserService {
 private final UserRepository users;
 public CurrentUserService(UserRepository users){this.users=users;}
 public AppUser get(){
  Authentication auth=SecurityContextHolder.getContext().getAuthentication();
  if(auth==null||auth.getName()==null)throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Not authenticated");
  return users.findByEmail(auth.getName()).orElseThrow(()->new ResponseStatusException(HttpStatus.UNAUTHORIZED,"User not found"));
 }
}

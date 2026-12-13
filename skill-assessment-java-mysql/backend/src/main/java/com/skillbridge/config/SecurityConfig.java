package com.skillbridge.config;

import com.skillbridge.model.AppUser;
import com.skillbridge.repository.UserRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.lang.NonNull;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import java.io.IOException;
import java.util.List;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
 @Bean
 @SuppressWarnings("unused")
 PasswordEncoder passwordEncoder(){return new BCryptPasswordEncoder();}
 @Bean
 @SuppressWarnings("unused")
 SecurityFilterChain filterChain(HttpSecurity http,UserRepository users) throws Exception {
  http.csrf(csrf->csrf.disable())
   .cors(cors->{})
   .sessionManagement(sm->sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
   .exceptionHandling(ex->ex.authenticationEntryPoint((req,res,e)->res.sendError(HttpServletResponse.SC_UNAUTHORIZED,"Unauthorized")))
   .authorizeHttpRequests(auth->auth
     .requestMatchers("/api/auth/**","/error").permitAll()
     .anyRequest().authenticated())
   .addFilterBefore(new TokenFilter(users),UsernamePasswordAuthenticationFilter.class);
  return http.build();
 }
 @Bean
 @SuppressWarnings("unused")
 CorsConfigurationSource corsConfigurationSource(){
  CorsConfiguration c=new CorsConfiguration();
  c.setAllowedOriginPatterns(List.of("http://localhost:*","http://127.0.0.1:*"));
  c.setAllowedMethods(List.of("GET","POST","PUT","DELETE","OPTIONS"));
  c.setAllowedHeaders(List.of("Authorization","Content-Type"));
  c.setAllowCredentials(false);
  UrlBasedCorsConfigurationSource s=new UrlBasedCorsConfigurationSource();s.registerCorsConfiguration("/**",c);return s;
 }
 static class TokenFilter extends OncePerRequestFilter {
  private final UserRepository users;
  TokenFilter(UserRepository users){this.users=users;}
  @Override protected void doFilterInternal(@NonNull HttpServletRequest req, @NonNull HttpServletResponse res, @NonNull FilterChain chain) throws ServletException,IOException {
   String h=req.getHeader("Authorization");
   if(h!=null && h.startsWith("Bearer ")){
    String token=h.substring(7).trim();
    AppUser u=token.isEmpty()?null:users.findByAuthToken(token).orElse(null);
    if(u!=null){
     var auth=new UsernamePasswordAuthenticationToken(u.getEmail(),null,List.of(new SimpleGrantedAuthority("ROLE_USER")));
     org.springframework.security.core.context.SecurityContextHolder.getContext().setAuthentication(auth);
    }
   }
   chain.doFilter(req,res);
  }
 }
}

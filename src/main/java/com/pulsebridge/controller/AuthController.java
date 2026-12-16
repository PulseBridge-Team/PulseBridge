package com.pulsebridge.controller;

import com.pulsebridge.model.UserAccount;
import com.pulsebridge.repository.UserAccountRepository;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.Map;

@RestController @RequestMapping("/api/auth")
public class AuthController {
 private final UserAccountRepository users; private final PasswordEncoder encoder;
 @Value("${pulsebridge.admin-signup-code:PB-ADMIN-2026}") private String adminCode;
 public AuthController(UserAccountRepository users, PasswordEncoder encoder){this.users=users;this.encoder=encoder;}
 public record SignupRequest(@NotBlank @Size(max=100) String fullName,@Email @NotBlank String email,@NotBlank @Size(min=8,max=72) String password,String role,String adminCode){}
 public record LoginRequest(@Email @NotBlank String email,@NotBlank String password){}
 private Map<String,Object> profile(UserAccount u){return Map.of("id",u.getId(),"fullName",u.getFullName(),"email",u.getEmail(),"role",u.getRole());}
 @PostMapping("/signup") @ResponseStatus(HttpStatus.CREATED) public Map<String,Object> signup(@Valid @RequestBody SignupRequest r,HttpSession session){
  if(users.existsByEmailIgnoreCase(r.email().trim())) throw new ResponseStatusException(HttpStatus.CONFLICT,"An account with this email already exists.");
  String role="USER"; if("ADMIN".equalsIgnoreCase(r.role())) { if(r.adminCode()==null || !adminCode.equals(r.adminCode())) throw new ResponseStatusException(HttpStatus.FORBIDDEN,"Invalid admin registration code."); role="ADMIN"; }
  UserAccount u=users.save(new UserAccount(r.fullName().trim(),r.email().trim().toLowerCase(),encoder.encode(r.password()),role)); session.setAttribute("userId",u.getId()); session.setAttribute("role",u.getRole()); return profile(u);
 }
 @PostMapping("/login") public Map<String,Object> login(@Valid @RequestBody LoginRequest r,HttpSession session){
  UserAccount u=users.findByEmailIgnoreCase(r.email().trim()).orElseThrow(()->new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Invalid email or password."));
  if(!encoder.matches(r.password(),u.getPasswordHash())) throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Invalid email or password."); session.setAttribute("userId",u.getId()); session.setAttribute("role",u.getRole()); return profile(u);
 }
 @GetMapping("/me") public Map<String,Object> me(HttpSession session){Object id=session.getAttribute("userId"); if(!(id instanceof Long)) throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Please log in."); UserAccount u=users.findById((Long)id).orElseThrow(()->new ResponseStatusException(HttpStatus.UNAUTHORIZED)); return profile(u);}
 @PostMapping("/logout") public Map<String,String> logout(HttpSession session){session.invalidate();return Map.of("message","Logged out successfully.");}
}

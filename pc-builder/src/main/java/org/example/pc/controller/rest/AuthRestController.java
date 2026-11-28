package org.example.pc.controller.rest;

import org.example.pc.dto.AuthRequest;
import org.example.pc.dto.AuthResponse;
import org.example.pc.dto.ErrorResponse;
import org.example.pc.model.UserModel;
import org.example.pc.security.JwtService;
import org.example.pc.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "Аутентификация")
public class AuthRestController {

    @Autowired private AuthenticationManager authenticationManager;
    @Autowired private JwtService jwtService;
    @Autowired private UserService userService;

    @PostMapping("/login")
    @Operation(summary = "Вход и получение JWT")
    public ResponseEntity<?> login(@Valid @RequestBody AuthRequest req) {
        try {
            Authentication auth = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword()));
            UserDetails details = (UserDetails) auth.getPrincipal();
            String token = jwtService.generateToken(details);
            UserModel user = userService.findByUsername(req.getUsername()).orElseThrow();
            return ResponseEntity.ok(new AuthResponse(token, user.getUsername(), user.getRoleNames()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new ErrorResponse(401, "Неверный логин или пароль", "/api/auth/login"));
        }
    }
}
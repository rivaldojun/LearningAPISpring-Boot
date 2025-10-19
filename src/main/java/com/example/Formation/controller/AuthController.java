package com.example.Formation.controller;

import com.example.Formation.dto.request.LoginDTO;
import com.example.Formation.dto.request.UserCredentialsDTO;
import com.example.Formation.dto.response.LoginResponseDTO;
import com.example.Formation.model.entity.User;
import com.example.Formation.service.AuthService;
import com.example.Formation.service.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    @Autowired
    private final AuthService authService;
    @Autowired
    private final JwtService jwtService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginDTO dto){
        User user = authService.login(dto);
        String jwtToken = jwtService.generateToken(user);
        LoginResponseDTO response = new LoginResponseDTO(jwtToken, jwtService.getExpiration_ms());
        return ResponseEntity.ok(response);
    }

    @PostMapping("/signup")
    public ResponseEntity<User> login(@RequestBody UserCredentialsDTO dto){
        User user = authService.signup(dto);
        return ResponseEntity.ok(user);
    }
}

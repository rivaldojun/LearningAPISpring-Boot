package com.example.Formation.service;

import com.example.Formation.dto.request.LoginDTO;
import com.example.Formation.dto.request.UserCredentialsDTO;
import com.example.Formation.model.entity.Etudiant;
import com.example.Formation.model.entity.Prof;
import com.example.Formation.model.entity.User;
import com.example.Formation.model.enums.Role;
import com.example.Formation.repository.EtudiantRepository;
import com.example.Formation.repository.ProfRepository;
import com.example.Formation.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    @Autowired
    private final UserRepository userRepository;
    @Autowired
    private final JwtService jwtService;
    @Autowired
    private final AuthenticationManager authenticationManager;
    @Autowired
    private final PasswordEncoder passwordEncoder;
    @Autowired
    private final ProfRepository profRepository;
    @Autowired
    private final EtudiantRepository etudiantRepository;

    public User login(LoginDTO dto){
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(dto.email(),dto.password()));
        return userRepository.findByEmail(dto.email());
    }

    public User signup(UserCredentialsDTO dto) {
        if (userRepository.existsByEmail(dto.email())) {
            throw new RuntimeException("Un compte avec cet email existe déjà");
        }
        User user;
        if (dto.role() == Role.PROF) {
            user = new Prof();
        } else if (dto.role() == Role.ETUDIANT) {
            user = new Etudiant();
        } else {
            throw new RuntimeException("Rôle non supporté");
        }

        user.setEmail(dto.email());
        user.setPassword(passwordEncoder.encode(dto.password()));
        user.setRole(dto.role());
        return userRepository.save(user);
    }

}

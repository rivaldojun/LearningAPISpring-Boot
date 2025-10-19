package com.example.Formation.service;

import com.example.Formation.dto.request.UserCredentialsDTO;
import com.example.Formation.model.entity.User;
import com.example.Formation.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    @Autowired
    private final UserRepository userRepository;
     private final PasswordEncoder passwordEncoder;


    public List<User> getAllUsers(){
        return userRepository.findAll();
    }

    public User getUserById(Long Id){
        return userRepository.findById(Id).orElseThrow(()-> new RuntimeException("Utilisateur introuvable"));
    }

    public User updatePassword(Long id, String newPassword) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));
        user.setPassword(passwordEncoder.encode(newPassword));
        return userRepository.save(user);
    }



}

package com.example.Formation.controller;

import com.example.Formation.dto.request.UpdatePasswordDTO;
import com.example.Formation.dto.request.UserCredentialsDTO;
import com.example.Formation.model.entity.User;
import com.example.Formation.repository.UserRepository;
import com.example.Formation.service.UserService;
import lombok.RequiredArgsConstructor;
import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {
    private static final Logger log = LogManager.getLogger(UserController.class);
    @Autowired
    private final UserService userService;

    @GetMapping("/")
    public List<User> getAllUsers(){
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable("id") Long Id){
        System.out.println(userService.getUserById(Id)+"*************USER*************");
        return userService.getUserById(Id);

    }

    @PostMapping("update-password/{id}")
    public User updatePassword(@PathVariable("id") Long Id, @RequestBody UpdatePasswordDTO dto){
        return userService.updatePassword(Id,dto.password());
    }
}

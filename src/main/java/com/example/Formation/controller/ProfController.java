package com.example.Formation.controller;

import com.example.Formation.dto.request.ProfDTO;
import com.example.Formation.dto.request.UserCredentialsDTO;
import com.example.Formation.model.entity.Prof;
import com.example.Formation.model.entity.User;
import com.example.Formation.service.ProfService;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.apache.logging.log4j.Level;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Log4j2
@RestController
@RequestMapping("/profs")
@RequiredArgsConstructor
public class ProfController {

    @Autowired
    private final ProfService profService;


    @GetMapping("/")
    public List<Prof> getAllProfs(){
        return profService.getAllProfs();
    }

    @GetMapping("/{id}")
    public Prof getProfById(@PathVariable("id") Long Id){
        return profService.getProfById(Id);
    }

    @PutMapping("/{id}")
    public Prof updateProfProfile(@PathVariable("id") Long Id, @RequestBody ProfDTO dto){
        log.info("dto"+dto);
        return profService.createOrUpdateProfProfile(Id, dto);
    }


}

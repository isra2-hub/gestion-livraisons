package com.fsb.projet1.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fsb.projet1.entity.User;
import com.fsb.projet1.services.LivreurService;

@RestController 
@RequestMapping ("/admin/livreur")
public class LivreurController {
    private final LivreurService livreurService;
    public LivreurController(LivreurService livreurService){
        this.livreurService=livreurService;
    }

    @GetMapping
    public List<User> getAllLivreurs() {
        return livreurService.getAllLivreurs();
    }
}

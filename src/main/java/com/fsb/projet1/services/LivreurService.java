package com.fsb.projet1.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.fsb.projet1.entity.Role;
import com.fsb.projet1.entity.User;
import com.fsb.projet1.repository.UserRepository;

@Service 
public class LivreurService {
 private final UserRepository userRepository;

    public LivreurService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getAllLivreurs() {
        return userRepository.findByRole(Role.LIVREUR);
    }}

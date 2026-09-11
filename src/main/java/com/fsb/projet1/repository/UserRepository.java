package com.fsb.projet1.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fsb.projet1.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
 Optional<User> findByEmail(String email);   
 boolean existsByemail(String email);
}

package com.fsb.projet1.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fsb.projet1.entity.Role;
import com.fsb.projet1.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
 Optional<User> findByEmail(String email);   
 boolean existsByemail(String email);
     List<User> findByRole(Role role);
long countByRole(Role role);
}

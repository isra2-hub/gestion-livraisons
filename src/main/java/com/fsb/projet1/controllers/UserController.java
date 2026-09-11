package com.fsb.projet1.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fsb.projet1.entity.User;
import com.fsb.projet1.services.UserService;
@RestController 
@RequestMapping ("/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }
@PostMapping()
public ResponseEntity<User> createUser(@RequestBody User user){
    User createdUser=userService.createUser(user);
    return ResponseEntity.ok(createdUser);
}
@GetMapping ()
public ResponseEntity<List<User>>getAllUsers(){
    List<User> users=userService.getAllUsers();
    return ResponseEntity.ok(users);}
@GetMapping ({"/{id}"})
public ResponseEntity<User> getUserById(@PathVariable Long id){
    User user=userService.getUserById(id);
    return ResponseEntity.ok(user);
}
@GetMapping ("/email/{email}")
public ResponseEntity<User> getUserByEmail(@PathVariable String email){
    User user=userService.getByEmail(email);
    return ResponseEntity.ok(user);
}
@PutMapping ("/{id}")
public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User user){
    User updatedUser=userService.updateUser(id, user);
    return ResponseEntity.ok(updatedUser);
}
@DeleteMapping ("/{id}")
public ResponseEntity<Void> deleteUser(@PathVariable Long id){
    userService.deleteUser(id);
    return ResponseEntity.noContent().build();
}
//n7b ntl3 chkn user connecté tw
@GetMapping("/me")
public User getCurrentUser(Authentication authentication) {

    String email = authentication.getName();

    return userService.getByEmail(email);
}

}
package com.fsb.projet1.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fsb.projet1.dto.requestes.ClientAdminDTO;
import com.fsb.projet1.dto.requestes.ForgotPasswordRequest;
import com.fsb.projet1.dto.requestes.LivreurDTO;
import com.fsb.projet1.dto.requestes.UpdateProfileRequest;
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
@PutMapping ("/me")
public ResponseEntity<User>updateMyprofil( @AuthenticationPrincipal UserDetails userDetails,
        @RequestBody UpdateProfileRequest request){
                User updatedUser = userService.updateProfile(
            userDetails.getUsername(),
            request.getName(),
            request.getEmail()
    );

    return ResponseEntity.ok(updatedUser);

        }
@PostMapping("/forgot-password")
public ResponseEntity<?> forgotPassword(
        @RequestBody ForgotPasswordRequest request) {

    userService.forgotPassword(request.getEmail());

    return ResponseEntity.ok(
            "Si cet email existe, un lien de réinitialisation sera envoyé."
    );
}
@GetMapping("/clients")
public List<ClientAdminDTO> getClientsForAdmin() {
    return userService.getClientsForAdmin();
}
 @GetMapping("/livreurs")
public List<LivreurDTO> getLivreursForAdmin() {
    return userService.getLivreursForAdmin();
} 
@PostMapping("/livreurs") public ResponseEntity<User> createLivreur(@RequestBody User user) {
     return ResponseEntity.ok( userService.createLivreur(user) ); }
}
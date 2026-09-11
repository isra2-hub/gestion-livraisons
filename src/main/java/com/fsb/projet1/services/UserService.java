package com.fsb.projet1.services;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.fsb.projet1.dto.requestes.RegisterRequest;
import com.fsb.projet1.entity.Role;
import com.fsb.projet1.entity.User;
import com.fsb.projet1.exceptions.DuplicateException;
import com.fsb.projet1.exceptions.ResourceNotFoundException;
import com.fsb.projet1.repository.UserRepository;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }
public User createUser(User user){
    user.setPassword(passwordEncoder.encode(user.getPassword()));
    return userRepository.save(user);
}
public List<User> getAllUsers(){
    return userRepository.findAll();
}
public User getUserById(Long id){
    return userRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("User not found with id: "+id));
}

public User getByEmail(String email){

    return userRepository.findByEmail(email).orElseThrow(()->new ResourceNotFoundException("User not found with email: "+email));
}
public User updateUser(Long id, User updatedUser){
    User user = getUserById(id);
    user.setName(updatedUser.getName());
    user.setEmail(updatedUser.getEmail());
    user.setPassword(passwordEncoder.encode(updatedUser.getPassword()));
    user.setRole(updatedUser.getRole());
    return userRepository.save(user);
}
public void deleteUser(Long id){
    User user = getUserById(id);
    userRepository.delete(user);
}
public User Register(RegisterRequest registerRequest){
    if(userRepository.existsByemail(registerRequest.getEmail())){
        throw new DuplicateException("Email already exists");
    }
    User user = new User();
    user.setName(registerRequest.getName());
    user.setEmail(registerRequest.getEmail());
    user.setPassword(registerRequest.getPassword());
user.setRole(Role.USER);
    return createUser(user);
}

}
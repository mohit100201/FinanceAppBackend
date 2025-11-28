package com.example.demo.auth.controller;



import com.example.demo.auth.entity.UserEntity;
import com.example.demo.auth.exception.UserNotFoundException;
import com.example.demo.auth.repository.UserRepository;
import com.example.demo.auth.util.JWTUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    AuthenticationManager authenticationManager;
    @Autowired
    UserRepository userRepository;
    @Autowired
    PasswordEncoder encoder;
    @Autowired
    JWTUtil jwtUtils;
    @PostMapping("/signin")
    public ResponseEntity<Map<String, Object>> authenticateUser(@RequestBody UserEntity user) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        user.getUsername(),
                        user.getPassword()
                )
        );
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();


        // Creating a JSON response
        Map<String, Object> response = new HashMap<>();
        response.put("token", jwtUtils.generateToken(userDetails.getUsername()));
        response.put("username", userDetails.getUsername());

        return ResponseEntity.ok(response);
    }
    @PostMapping("/signup")
    public ResponseEntity<Map<String, Object>> registerUser(@RequestBody UserEntity user) {
        if (userRepository.existsByUsername(user.getUsername())) {
            Map<String, Object> response = new HashMap<>();
            response.put("error", "Username is already taken!");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
        // Create new user's account
        UserEntity newUser = new UserEntity(
                null,
                user.getUsername(),
                encoder.encode(user.getPassword())
        );
        userRepository.save(newUser);
        // Creating a JSON response
        Map<String, Object> response = new HashMap<>();
        response.put("token", jwtUtils.generateToken(newUser.getUsername()));
        response.put("username", newUser.getUsername());

        return ResponseEntity.ok(response);
    }


//    @GetMapping (value = "/users/{id}")
//    public ResponseEntity<Object> ValidateUser(@PathVariable("id") String id, @RequestBody UserEntity user) {
//        UserExceptionController userExceptionController = new UserExceptionController();
//
//
//        Optional<UserEntity> existingUser = Optional.ofNullable(userRepository.findByUsername(id));
//
//        if(existingUser.isEmpty()){
//           return  userExceptionController.handleUserNotFoundException( new UserNotFoundException("User with ID " + id + " not found."));
//
//
//        }
//
//
//
//
//        return new ResponseEntity<>("User is validated successfully", HttpStatus.OK);
//
//    }

    @GetMapping("/users/{username}")
    @CrossOrigin(origins = "http://localhost:3000")
    public ResponseEntity<Map<String, Object>> getUserId(@PathVariable("username") String username) throws UserNotFoundException {
        UserEntity user = userRepository.findByUsername(username);
        if (user == null) {
            throw new UserNotFoundException("User with username " + username + " not found.");
        }

        Map<String, Object> response = new HashMap<>();
        response.put("id", user.getId());
        return ResponseEntity.ok(response);
    }




}

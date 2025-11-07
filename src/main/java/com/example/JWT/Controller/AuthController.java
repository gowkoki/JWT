package com.example.JWT.Controller;

import com.example.JWT.Entity.User;
import com.example.JWT.Repository.UserRepository;
import com.example.JWT.Service.UserService;
import com.example.JWT.Util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private UserService userService;
    private UserRepository userRepository;
    private PasswordEncoder passwordEncoder;
    private JwtUtil jwtUtil;
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody Map<String, String> body){
        String email = body.get("email");
        String password = passwordEncoder.encode(body.get("password"));

        if(userRepository.findByEmail(email).isPresent()){
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Email already exist");
        }
        userService.createUser(User.builder().email(email).password(password).build());

        return new ResponseEntity<>("Registered Successfully",HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody Map<String, String> body){
        String email = body.get("email");
        String password = body.get("password");

        if(userRepository.findByEmail(email).isEmpty()){
            return new ResponseEntity<>("email not found",HttpStatus.UNAUTHORIZED);
        }

        User user = userRepository.findByEmail(email).get();

        if(!passwordEncoder.matches(user.getPassword(),password)){
            return new ResponseEntity<>("Password wrong",HttpStatus.UNAUTHORIZED);
        }

        String token = jwtUtil.generateToken(email);
        return ResponseEntity.ok(Map.of("token",token));

    }


}

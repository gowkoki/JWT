package com.example.JWT.Service;

import com.example.JWT.Entity.User;
import com.example.JWT.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public User createUser(User user){
        return userRepository.save(user);
    }

    public  User getUserById(Long id) {
        return userRepository.findById(id).orElseThrow(()-> new RuntimeException("something went wrong"));
    }
}

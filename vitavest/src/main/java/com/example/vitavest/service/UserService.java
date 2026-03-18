package com.example.vitavest.service;

import com.example.vitavest.model.User;
import com.example.vitavest.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EmailService emailService;

    public String register(User user) {
        if (userRepository.findByEmail(user.getEmail()) != null)
            return "exists";
        userRepository.save(user);
        emailService.sendWelcomeMail(user.getEmail(), user.getName());
        return "success";
    }

    public User login(String email, String password) {
        return userRepository.findByEmailAndPassword(email, password);
    }
}

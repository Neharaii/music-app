package com.example.musicapp.controller;

import com.example.musicapp.model.User;
import com.example.musicapp.model.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // ✅ Show login form (Thymeleaf)
    @GetMapping("/login")
    public String loginPage() {
        return "login";  // renders login.html
    }

    // ✅ Show signup form
    @GetMapping("/signup")
    public String showSignupForm(Model model) {
        model.addAttribute("user", new User());
        return "signup";  // renders signup.html
    }

    // ✅ Handle signup form submission
    @PostMapping("/signup")
    public String processSignup(@ModelAttribute("user") User user, Model model) {
        Optional<User> existingUser = userRepository.findByUsername(user.getUsername());

        if (existingUser.isPresent()) {
            model.addAttribute("error", "Username already exists!");
            return "signup";
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole("USER");  // or ADMIN
        userRepository.save(user);
        return "redirect:/login?signup=success";
    }
}


package com.aarya.travel_tourism_web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Controller
public class SignupController {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder =
            new BCryptPasswordEncoder();

    public SignupController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostMapping("/signup")
    public String signup(
            @RequestParam String fullName,
            @RequestParam String email,
            @RequestParam String username,
            @RequestParam String password,
            Model model) {

        if (userRepository.existsByUsername(username)) {
            model.addAttribute("message", "Username already exists!");
            return "signup";
        }

        if (userRepository.existsByEmail(email)) {
            model.addAttribute("message", "Email already registered!");
            return "signup";
        }

        User user = new User(
                fullName,
                email,
                username,
                passwordEncoder.encode(password)
        );

        userRepository.save(user);

        return "redirect:/success";
    }
}

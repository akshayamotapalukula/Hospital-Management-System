
package com.hospital.controller;

import com.hospital.model.User;
import com.hospital.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("user", new User());
        return "users/register";
    }

    @PostMapping("/register")
public String registerUser(User user, Model model) {
    try {
        userService.registerUser(user);
        return "redirect:/users/login?registered=true";
    } catch (Exception e) {
        model.addAttribute("error", "Registration failed: " + e.getMessage());
        model.addAttribute("user", user);
        return "users/register";
    }
}

    @GetMapping("/login")
    public String showLoginPage() {
        return "users/login";
    }
}

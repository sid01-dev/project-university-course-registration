package com.example.coursereg.web;

import com.example.coursereg.model.Student;
import com.example.coursereg.service.StudentService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {
    private final StudentService studentService;

    public AuthController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/register")
    public String registerForm() { return "register"; }

    @PostMapping("/register")
    public String register(@RequestParam String username, @RequestParam String password, HttpSession session, Model model) {
        if (username == null || username.trim().isEmpty() || password == null || password.isEmpty()) {
            model.addAttribute("error", "Please provide username and password.");
            return "register";
        }
        if (studentService.findByUsername(username).isPresent()) {
            model.addAttribute("error", "Username already taken.");
            return "register";
        }
        Student s = studentService.register(username.trim(), password);
        session.setAttribute("studentId", s.getId());
        return "redirect:/";
    }

    @GetMapping("/login")
    public String loginForm() { return "login"; }

    @PostMapping("/login")
    public String login(@RequestParam String username, @RequestParam String password, HttpSession session, Model model) {
        Student s = studentService.findByUsername(username).orElse(null);
        if (s == null || !studentService.checkPassword(s, password)) {
            model.addAttribute("error", "Invalid credentials.");
            return "login";
        }
        session.setAttribute("studentId", s.getId());
        return "redirect:/";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}

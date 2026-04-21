package com.example.registration.controller;

import com.example.registration.model.Student;
import com.example.registration.service.StudentService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class StudentController {

    @Autowired
    private StudentService service;

    // ================= LOGIN =================

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        HttpSession session,
                        Model model) {

        // Step 1: check if user exists
        Student existing = service.findByEmail(email);

        if (existing == null) {
            model.addAttribute("error", "User not found. Please register.");
            return "login";
        }

        // Step 2: check password
        if (!existing.getPassword().equals(password)) {
            model.addAttribute("error", "Wrong password.");
            return "login";
        }

        // Step 3: check approval
        if (!existing.getStatus().equals("approved")) {
            model.addAttribute("error", "Wait for admin approval.");
            return "login";
        }

        // SUCCESS LOGIN
        session.setAttribute("student", existing);

        System.out.println("LOGIN SUCCESS: " + existing);

        return "redirect:/student/dashboard";
    }

    // ================= DASHBOARD =================

    @GetMapping("/student/dashboard")
    public String dashboard(HttpSession session, Model model) {

        Student student = (Student) session.getAttribute("student");

        System.out.println("SESSION VALUE = " + student);

        if (student == null) {
            return "redirect:/login";
        }

        model.addAttribute("student", student);

        return "student-dashboard";
    }

    // ================= REGISTER =================

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/register")
    public String registerStudent(@RequestParam String name,
                                  @RequestParam String email,
                                  @RequestParam String course,
                                  @RequestParam String password,
                                  Model model) {

        Student existing = service.findByEmail(email);

        if (existing != null) {
            model.addAttribute("error", "Email already registered!");
            return "register";
        }

        Student s = new Student();
        s.setName(name);
        s.setEmail(email);
        s.setCourse(course);
        s.setPassword(password);
        s.setStatus("pending");

        service.saveStudent(s);

        model.addAttribute("success", "Registration successful! Wait for admin approval.");
        return "login";
    }

    // ================= LOGOUT =================

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
package com.example.registration.controller;

import com.example.registration.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AdminController {

    @Autowired
    private StudentService service;

    // ADMIN DASHBOARD
    @GetMapping("/admin/dashboard")
    public String adminDashboard(Model model) {
        model.addAttribute("students", service.getAllStudents());
        return "admin-dashboard";
    }

    // APPROVE STUDENT
    @GetMapping("/admin/approve/{id}")
    public String approve(@PathVariable Long id) {
        service.approve(id);
        return "redirect:/admin/dashboard";
    }

    // REJECT STUDENT
    @GetMapping("/admin/reject/{id}")
    public String reject(@PathVariable Long id) {
        service.reject(id);
        return "redirect:/admin/dashboard";
    }

    // DELETE STUDENT
    @GetMapping("/admin/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteStudent(id);
        return "redirect:/admin/dashboard";
    }
}

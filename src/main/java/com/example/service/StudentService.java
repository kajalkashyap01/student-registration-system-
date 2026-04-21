package com.example.registration.service;

import com.example.registration.model.Student;
import com.example.registration.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repo;

    // ================= REGISTER =================
    public Student saveStudent(Student s) {

        // default status = pending
        s.setStatus("pending");

        // password safety
        if (s.getPassword() == null || s.getPassword().isEmpty()) {
            s.setPassword("1234");
        }

        return repo.save(s);
    }

    // ================= GET ALL =================
    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    // ================= APPROVE =================
    public Student approve(Long id) {
        Student s = repo.findById(id).orElse(null);
        if (s != null) {
            s.setStatus("approved");
            return repo.save(s);
        }
        return null;
    }

    // ================= REJECT =================
    public Student reject(Long id) {
        Student s = repo.findById(id).orElse(null);
        if (s != null) {
            s.setStatus("rejected");
            return repo.save(s);
        }
        return null;
    }

    // ================= DELETE =================
    public void deleteStudent(Long id) {
        repo.deleteById(id);
    }

    // ================= LOGIN (ONLY APPROVED) =================
    public Student studentLogin(String email, String password) {

        Student s = repo.findByEmail(email);

        if (s != null &&
            s.getPassword().equals(password) &&
            s.getStatus().equals("approved")) {

            return s;
        }

        return null;
    }

    // ================= FIND BY EMAIL =================
    public Student findByEmail(String email) {
        return repo.findByEmail(email);
    }
}
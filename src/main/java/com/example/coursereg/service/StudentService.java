package com.example.coursereg.service;

import com.example.coursereg.model.Student;
import com.example.coursereg.repo.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCrypt;

import java.util.Optional;

@Service
public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student register(String username, String rawPassword) {
        Student s = new Student();
        s.setUsername(username);
        String hash = BCrypt.hashpw(rawPassword, BCrypt.gensalt());
        s.setPasswordHash(hash);
        return studentRepository.save(s);
    }

    public Optional<Student> findByUsername(String username) {
        return studentRepository.findByUsername(username);
    }

    public boolean checkPassword(Student student, String raw) {
        if (student == null) return false;
        return BCrypt.checkpw(raw, student.getPasswordHash());
    }

    public Optional<Student> findById(Long id) {
        return studentRepository.findById(id);
    }
}

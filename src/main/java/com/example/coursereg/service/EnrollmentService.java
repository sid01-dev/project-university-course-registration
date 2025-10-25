package com.example.coursereg.service;

import com.example.coursereg.model.Course;
import com.example.coursereg.model.Enrollment;
import com.example.coursereg.model.Student;
import com.example.coursereg.repo.CourseRepository;
import com.example.coursereg.repo.EnrollmentRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final CourseRepository courseRepository;

    private final int creditLimit;

    public EnrollmentService(EnrollmentRepository enrollmentRepository, CourseRepository courseRepository,
                             @Value("${app.credit-limit:18}") int creditLimit) {
        this.enrollmentRepository = enrollmentRepository;
        this.courseRepository = courseRepository;
        this.creditLimit = creditLimit;
    }

    public List<Enrollment> getEnrollmentsForStudent(Student s) {
        return enrollmentRepository.findByStudent(s);
    }

    public long enrolledCount(Course c) {
        return enrollmentRepository.countByCourse(c);
    }

    public int currentCredits(Student s) {
        return getEnrollmentsForStudent(s).stream().mapToInt(e -> e.getCourse().getCredits()).sum();
    }

    @Transactional
    public String enroll(Student s, Long courseId) {
        Course c = courseRepository.findById(courseId).orElse(null);
        if (c == null) return "Course not found.";
        if (enrollmentRepository.findByStudentAndCourse(s, c).isPresent()) return "Already enrolled.";
        long count = enrollmentRepository.countByCourse(c);
        if (count >= c.getCapacity()) return "Course is full.";
        int current = currentCredits(s);
        if (current + c.getCredits() > creditLimit) return "Enrolling would exceed credit limit (" + creditLimit + ").";
        Enrollment en = new Enrollment();
        en.setStudent(s);
        en.setCourse(c);
        enrollmentRepository.save(en);
        return "OK";
    }
}

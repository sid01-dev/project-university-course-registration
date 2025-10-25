package com.example.coursereg.repo;

import com.example.coursereg.model.Enrollment;
import com.example.coursereg.model.Student;
import com.example.coursereg.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    List<Enrollment> findByStudent(Student student);
    long countByCourse(Course course);
    Optional<Enrollment> findByStudentAndCourse(Student student, Course course);
}

package com.example.coursereg.web;

import com.example.coursereg.model.Course;
import com.example.coursereg.model.Student;
import com.example.coursereg.repo.CourseRepository;
import com.example.coursereg.repo.StudentRepository;
import com.example.coursereg.service.EnrollmentService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class CourseController {
    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;
    private final EnrollmentService enrollmentService;

    public CourseController(CourseRepository courseRepository, StudentRepository studentRepository, EnrollmentService enrollmentService) {
        this.courseRepository = courseRepository;
        this.studentRepository = studentRepository;
        this.enrollmentService = enrollmentService;
    }

    @GetMapping("/courses")
    public String list(Model model, HttpSession session) {
        Long sid = (Long) session.getAttribute("studentId");
        if (sid == null) return "redirect:/login";
        Student s = studentRepository.findById(sid).orElse(null);
        List<Course> courses = courseRepository.findAll();
        model.addAttribute("courses", courses);
        model.addAttribute("student", s);
        model.addAttribute("currentCredits", enrollmentService.currentCredits(s));
        model.addAttribute("creditLimit", Integer.parseInt(System.getProperty("app.credit-limit", "18")));
        return "courses";
    }

    @PostMapping("/enroll/{courseId}")
    public String enroll(@PathVariable Long courseId, HttpSession session, Model model) {
        Long sid = (Long) session.getAttribute("studentId");
        if (sid == null) return "redirect:/login";
        Student s = studentRepository.findById(sid).orElse(null);
        String res = enrollmentService.enroll(s, courseId);
        if (!"OK".equals(res)) {
            model.addAttribute("error", res);
            return list(model, session);
        }
        return "redirect:/my-courses";
    }

    @GetMapping("/my-courses")
    public String myCourses(Model model, HttpSession session) {
        Long sid = (Long) session.getAttribute("studentId");
        if (sid == null) return "redirect:/login";
        Student s = studentRepository.findById(sid).orElse(null);
        model.addAttribute("enrollments", enrollmentService.getEnrollmentsForStudent(s));
        model.addAttribute("currentCredits", enrollmentService.currentCredits(s));
        model.addAttribute("creditLimit", Integer.parseInt(System.getProperty("app.credit-limit", "18")));
        return "enrolled";
    }
}

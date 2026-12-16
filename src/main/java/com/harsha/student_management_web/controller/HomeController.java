
package com.harsha.student_management_web.controller;

import com.harsha.student_management_web.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final StudentService studentService;

    public HomeController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute("totalStudents",
                studentService.getTotalStudents());

        model.addAttribute("newStudents",
                studentService.getNewStudentsLast7Days());

        return "index";
    }
}

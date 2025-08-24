package br.com.otavio.practice.controller;

import br.com.otavio.practice.model.dto.StudentDTO;
import br.com.otavio.practice.service.StudentService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/student")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("{id}")
    public StudentDTO findById(@PathVariable("id") Long id) {
        return studentService.findById(id);
    }
}

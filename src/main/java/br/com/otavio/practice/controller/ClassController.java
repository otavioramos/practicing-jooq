package br.com.otavio.practice.controller;

import br.com.otavio.practice.model.dto.StudentDTO;
import br.com.otavio.practice.service.ClassService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/class")
public class ClassController {

    private final ClassService service;

    public ClassController(ClassService service) {
        this.service = service;
    }

    @GetMapping("{id}/students")
    public List<StudentDTO> getStudentsByClassId(@PathVariable("id") Long classId) {
        return service.getStudentsByClassId(classId);
    }
}

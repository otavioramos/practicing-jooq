package br.com.otavio.practice.controller;

import br.com.otavio.practice.model.dto.ClassDTO;
import br.com.otavio.practice.model.dto.NewClassDTO;
import br.com.otavio.practice.model.dto.StudentDTO;
import br.com.otavio.practice.service.ClassService;
import org.springframework.web.bind.annotation.*;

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

    @PostMapping
    public ClassDTO insert(@RequestBody NewClassDTO newClass) {
        return service.insert(newClass.name(), newClass.totalHours());
    }
}

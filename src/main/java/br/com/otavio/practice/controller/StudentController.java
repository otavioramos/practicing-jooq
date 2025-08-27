package br.com.otavio.practice.controller;

import br.com.otavio.practice.model.dto.AddClassToStudentBodyDTO;
import br.com.otavio.practice.model.dto.NewStudentDTO;
import br.com.otavio.practice.model.dto.StudentClassDTO;
import br.com.otavio.practice.model.dto.StudentDTO;
import br.com.otavio.practice.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/{id}")
    public StudentDTO findById(@PathVariable("id") Long id) {
        return studentService.findById(id);
    }

    @GetMapping("/{id}/class")
    public StudentClassDTO findStudentWithClassesById(@PathVariable("id") Long id) {
        return studentService.getStudentWithClasses(id);
    }

    @GetMapping("/class")
    public List<StudentDTO> getStudentsByNumberOfClasses(@RequestParam("greaterThan") Integer numberOfClasses) {
        return studentService.getStudentsByNumberOfClasses(numberOfClasses);
    }

    @PostMapping
    public StudentDTO insert(@RequestBody NewStudentDTO newStudent) {
        return studentService.insert(newStudent.name(), newStudent.dob());
    }

    @PutMapping("{id}/class")
    public StudentClassDTO update(@PathVariable("id") Long studentId, @RequestBody AddClassToStudentBodyDTO dto) {
        return studentService.addClassToStudent(studentId, dto.classId());
    }
}

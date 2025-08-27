package br.com.otavio.practice.controller;

import br.com.otavio.practice.model.dto.ClassroomDTO;
import br.com.otavio.practice.model.dto.NewClassroomDTO;
import br.com.otavio.practice.service.ClassroomService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/classroom")
public class ClassroomController {

    private final ClassroomService service;

    public ClassroomController(ClassroomService service) {
        this.service = service;
    }

    @PostMapping
    public ClassroomDTO insert(@RequestBody NewClassroomDTO newClassroom) {
        return service.insert(newClassroom.name(),
                newClassroom.capacity(),
                newClassroom.active());
    }

    @GetMapping("{id}")
    public ClassroomDTO findById(@PathVariable Integer id) {
        return service.findById(id);
    }

    @GetMapping
    public List<ClassroomDTO> findAll() {
        return service.findAll();
    }
}

package br.com.otavio.practice.service;

import br.com.otavio.practice.model.dto.ClassroomDTO;
import br.com.otavio.practice.model.exception.ClassroomNotFoundException;
import br.com.otavio.practice.model.mapper.ClassroomMapper;
import br.com.otavio.practice.public_.tables.records.ClassroomRecord;
import br.com.otavio.practice.repository.ClassroomRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClassroomService {

    private final ClassroomRepository repository;

    public ClassroomService(ClassroomRepository repository) {
        this.repository = repository;
    }

    public ClassroomDTO findById(Integer id) {
        ClassroomRecord record = repository.findById(id);

        if (record == null) {
            throw new ClassroomNotFoundException("Classroom not found by id: " + id);
        }

        return ClassroomMapper.toClassroomDTO(record);
    }

    public List<ClassroomDTO> findAll() {
        List<ClassroomRecord> records = repository.findAll();

        return records.stream().map(ClassroomMapper::toClassroomDTO).toList();
    }

    public ClassroomDTO insert(String name, Short capacity, Boolean active) {
        repository.insert(name, capacity, active);

        ClassroomRecord record = repository.findByName(name);

        if (record == null) {
            throw new ClassroomNotFoundException("Classroom not found by name: " + name);
        }

        return ClassroomMapper.toClassroomDTO(record);
    }
}

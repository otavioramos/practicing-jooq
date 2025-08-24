package br.com.otavio.practice.service;

import br.com.otavio.practice.model.dto.StudentDTO;
import br.com.otavio.practice.model.exception.StudentNotFoundException;
import br.com.otavio.practice.model.mapper.StudentMapper;
import br.com.otavio.practice.public_.tables.records.StudentsRecord;
import br.com.otavio.practice.repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public StudentDTO findById(Long id) {
        StudentsRecord studentRecord = studentRepository.findById(id);

        if (studentRecord == null) {
            throw new StudentNotFoundException("Student not found by id " + id);
        }

        return StudentMapper.toStudentDTO(studentRecord);
    }
}

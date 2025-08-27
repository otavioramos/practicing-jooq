package br.com.otavio.practice.service;

import br.com.otavio.practice.model.dto.StudentDTO;
import br.com.otavio.practice.model.exception.StudentNotFoundException;
import br.com.otavio.practice.model.mapper.StudentMapper;
import br.com.otavio.practice.public_.tables.records.StudentsRecord;
import br.com.otavio.practice.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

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

    public StudentDTO insert(String name, String dobText) {
        LocalDate dob = LocalDate.parse(dobText, DateTimeFormatter.ofPattern("dd/MM/yyyy"));

        studentRepository.insert(name, dob);

        StudentsRecord studentRecord = studentRepository.findByName(name);

        if (studentRecord == null) {
            throw new StudentNotFoundException("Student not found by name " + name);
        }

        return StudentMapper.toStudentDTO(studentRecord);
    }
}

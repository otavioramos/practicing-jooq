package br.com.otavio.practice.service;

import br.com.otavio.practice.model.dto.StudentDTO;
import br.com.otavio.practice.model.mapper.StudentMapper;
import br.com.otavio.practice.public_.tables.records.StudentsRecord;
import br.com.otavio.practice.repository.ClassRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClassService {

    private final ClassRepository repository;

    public ClassService(ClassRepository repository) {
        this.repository = repository;
    }

    public List<StudentDTO> getStudentsByClassId(Long classId) {
        List<StudentsRecord> studentsRecords = repository.getStudentsByClassId(classId);

        return studentsRecords.stream().map(StudentMapper::toStudentDTO).toList();
    }
}

package br.com.otavio.practice.service;

import br.com.otavio.practice.model.dto.StudentClassDTO;
import br.com.otavio.practice.model.dto.StudentDTO;
import br.com.otavio.practice.model.exception.StudentNotFoundException;
import br.com.otavio.practice.model.mapper.StudentMapper;
import br.com.otavio.practice.public_.tables.records.StudentsRecord;
import br.com.otavio.practice.repository.StudentClassRepository;
import br.com.otavio.practice.repository.StudentRepository;
import org.jooq.Record2;
import org.jooq.Record7;
import org.jooq.Result;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final StudentClassRepository studentClassRepository;

    public StudentService(StudentRepository studentRepository,
                          StudentClassRepository studentClassRepository) {
        this.studentRepository = studentRepository;
        this.studentClassRepository = studentClassRepository;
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

    public StudentClassDTO addClassToStudent(Long studentId, Long classId) {
        studentClassRepository.insert(studentId, classId);

        return getStudentWithClasses(studentId);
    }

    public StudentClassDTO getStudentWithClasses(Long studentId) {
        Result<Record7<Long, String, LocalDate, Long, String, Short, Integer>> records =
                studentRepository.findStudentAndClassesByStudentId(studentId);

        return StudentMapper.toStudentClassDTO(records);
    }

    public List<StudentDTO> getStudentsByNumberOfClasses(Integer numberOfClasses) {
        Result<Record2<Long, Integer>> records = studentRepository
                .getStudentsByNumberOfClasses(numberOfClasses);

        if (records.isEmpty()) {
            return Collections.emptyList();
        }

        List<Long> ids = records.stream().map(Record2::value1).toList();

        List<StudentsRecord> records2 = studentRepository.findByIds(ids);

        return records2.stream().map(StudentMapper::toStudentDTO).toList();
    }
}

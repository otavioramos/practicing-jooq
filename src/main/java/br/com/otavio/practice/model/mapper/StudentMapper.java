package br.com.otavio.practice.model.mapper;

import br.com.otavio.practice.model.dto.ClassDTO;
import br.com.otavio.practice.model.dto.StudentClassDTO;
import br.com.otavio.practice.model.dto.StudentDTO;
import br.com.otavio.practice.public_.tables.records.StudentsRecord;
import org.jooq.Record7;
import org.jooq.Result;

import java.time.LocalDate;
import java.util.List;

public class StudentMapper {

    public static StudentDTO toStudentDTO(StudentsRecord studentsRecord) {
        return new StudentDTO(studentsRecord.getId(),
                studentsRecord.getName(),
                studentsRecord.getDob());
    }

    public static StudentClassDTO toStudentClassDTO(
            Result<Record7<Long, String, LocalDate, Long, String, Short, Integer>> records) {
        List<ClassDTO> classes = records.stream().map(r ->
           new ClassDTO(r.value4(),
                   r.value5(),
                   r.value6(),
                   r.value7()))
                .toList();

        Record7<Long, String, LocalDate, Long, String, Short, Integer> record = records.stream().findAny()
                .orElseThrow(() -> new RuntimeException("Invalid record"));

        return new StudentClassDTO(
                record.value1(), record.value2(), record.value3(), classes
        );
    }
}

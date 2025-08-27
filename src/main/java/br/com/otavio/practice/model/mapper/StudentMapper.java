package br.com.otavio.practice.model.mapper;

import br.com.otavio.practice.model.dto.StudentDTO;
import br.com.otavio.practice.public_.tables.records.StudentsRecord;

public class StudentMapper {

    public static StudentDTO toStudentDTO(StudentsRecord studentsRecord) {
        return new StudentDTO(studentsRecord.getId(),
                studentsRecord.getName(),
                studentsRecord.getDob());
    }
}

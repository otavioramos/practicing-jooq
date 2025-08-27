package br.com.otavio.practice.model.mapper;

import br.com.otavio.practice.model.dto.ClassDTO;
import br.com.otavio.practice.public_.tables.records.ClassesRecord;

public class ClassMapper {
    public static ClassDTO toClassDTO(ClassesRecord classesRecord) {
        return new ClassDTO(classesRecord.getId(),
                classesRecord.getName(),
                classesRecord.getTotalHours(),
                classesRecord.getClassroomId());
    }
}

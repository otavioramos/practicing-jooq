package br.com.otavio.practice.model.mapper;

import br.com.otavio.practice.model.dto.ClassroomDTO;
import br.com.otavio.practice.public_.tables.records.ClassroomRecord;

public class ClassroomMapper {
    public static ClassroomDTO toClassroomDTO(ClassroomRecord record) {
        return new ClassroomDTO(record.getId(), record.getName(), record.getCapacity(), record.getActive());
    }
}

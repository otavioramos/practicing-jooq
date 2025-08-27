package br.com.otavio.practice.repository;

import br.com.otavio.practice.public_.tables.records.ClassesRecord;
import br.com.otavio.practice.public_.tables.records.StudentsRecord;

import java.util.List;

public interface ClassRepository {
    ClassesRecord findByName(String name);

    List<StudentsRecord> getStudentsByClassId(Long id);

    void insert(String name, Short totalHours, Integer classroomId);
}

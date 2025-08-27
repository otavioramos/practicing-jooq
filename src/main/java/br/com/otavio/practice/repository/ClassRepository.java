package br.com.otavio.practice.repository;

import br.com.otavio.practice.public_.tables.records.StudentsRecord;

import java.util.List;

public interface ClassRepository {
    List<StudentsRecord> getStudentsByClassId(Long id);
}

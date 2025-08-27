package br.com.otavio.practice.repository;

import br.com.otavio.practice.public_.tables.records.StudentsRecord;
import org.jooq.Record7;
import org.jooq.Result;

import java.time.LocalDate;

public interface StudentRepository {

    StudentsRecord findById(Long id);

    StudentsRecord findByName(String name);

    void insert(String name, LocalDate dob);

    Result<Record7<Long, String, LocalDate, Long, String, Short, Integer>> findStudentAndClassesByStudentId(Long studentId);
}

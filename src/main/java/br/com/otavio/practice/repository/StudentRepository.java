package br.com.otavio.practice.repository;

import br.com.otavio.practice.public_.tables.records.StudentsRecord;
import org.jooq.Record2;
import org.jooq.Record7;
import org.jooq.Result;

import java.time.LocalDate;
import java.util.List;

public interface StudentRepository {

    StudentsRecord findById(Long id);

    List<StudentsRecord> findByIds(List<Long> ids);

    StudentsRecord findByName(String name);

    void insert(String name, LocalDate dob);

    Result<Record7<Long, String, LocalDate, Long, String, Short, Integer>> findStudentAndClassesByStudentId(Long studentId);

    Result<Record2<Long, Integer>> getStudentsByNumberOfClasses(Integer numberOfClasses);
}

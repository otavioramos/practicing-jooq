package br.com.otavio.practice.repository;

import br.com.otavio.practice.public_.tables.records.StudentsRecord;
import org.jooq.DSLContext;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

import static br.com.otavio.practice.public_.tables.Students.STUDENTS;

@Repository
public class StudentRepositoryImpl implements StudentRepository {

    private final DSLContext context;

    public StudentRepositoryImpl(DSLContext context) {
        this.context = context;
    }

    @Override
    public StudentsRecord findById(Long id) {
        return context
                .selectFrom(STUDENTS)
                .where(STUDENTS.ID.eq(id))
                .fetchOne();
    }

    @Override
    public StudentsRecord findByName(String name) {
        return context
                .selectFrom(STUDENTS)
                .where(STUDENTS.NAME.eq(name))
                .fetchOne();
    }

    @Override
    public void insert(String name, LocalDate dob) {
        int result = context
                .insertInto(STUDENTS, STUDENTS.NAME, STUDENTS.DOB)
                .values(name, dob)
                .execute();

        if (result != 1) {
            throw new RuntimeException("Student not inserted");
        }
    }
}

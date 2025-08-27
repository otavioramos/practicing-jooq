package br.com.otavio.practice.repository;

import br.com.otavio.practice.public_.tables.records.StudentsRecord;
import org.jooq.DSLContext;
import org.springframework.stereotype.Repository;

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
}

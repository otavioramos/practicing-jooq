package br.com.otavio.practice.repository;

import br.com.otavio.practice.public_.tables.records.StudentsRecord;
import org.jooq.DSLContext;
import org.springframework.stereotype.Repository;

import static br.com.otavio.practice.public_.tables.Students.STUDENTS;

@Repository
public class StudentRepositoryImpl implements StudentRepository {

    private final DSLContext create;

    public StudentRepositoryImpl(DSLContext create) {
        this.create = create;
    }

    @Override
    public StudentsRecord findById(Long id) {
        return create
                .selectFrom(STUDENTS)
                .where(STUDENTS.ID.eq(id))
                .fetchOne();
    }
}

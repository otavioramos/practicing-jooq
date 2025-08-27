package br.com.otavio.practice.repository;

import br.com.otavio.practice.public_.tables.records.ClassroomRecord;
import org.jooq.DSLContext;
import org.springframework.stereotype.Repository;

import java.util.List;

import static br.com.otavio.practice.public_.tables.Classroom.CLASSROOM;

@Repository
public class ClassroomRepositoryImpl implements ClassroomRepository {

    private final DSLContext context;

    public ClassroomRepositoryImpl(DSLContext context) {
        this.context = context;
    }

    @Override
    public void insert(String name, Short capacity, Boolean active) {
        int result = context
                .insertInto(CLASSROOM, CLASSROOM.NAME, CLASSROOM.CAPACITY, CLASSROOM.ACTIVE)
                .values(name, capacity, active)
                .execute();

        if (result != 1) {
            throw new RuntimeException("Classroom not inserted");
        }
    }

    @Override
    public ClassroomRecord findByName(String name) {
        return context
                .selectFrom(CLASSROOM)
                .where(CLASSROOM.NAME.eq(name))
                .fetchOne();
    }

    @Override
    public ClassroomRecord findById(Integer id) {
        return context
                .selectFrom(CLASSROOM)
                .where(CLASSROOM.ID.eq(id))
                .fetchOne();
    }

    @Override
    public List<ClassroomRecord> findAll() {
        return context
                .selectFrom(CLASSROOM)
                .fetch();
    }
}

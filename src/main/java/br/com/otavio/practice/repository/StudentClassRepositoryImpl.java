package br.com.otavio.practice.repository;

import org.jooq.DSLContext;
import org.springframework.stereotype.Repository;

import static br.com.otavio.practice.public_.tables.StudentsClasses.STUDENTS_CLASSES;

@Repository
public class StudentClassRepositoryImpl implements StudentClassRepository {

    private final DSLContext context;

    public StudentClassRepositoryImpl(DSLContext context) {
        this.context = context;
    }

    @Override
    public void insert(Long studentId, Long classId) {
        int result = context.insertInto(STUDENTS_CLASSES, STUDENTS_CLASSES.STUDENT_ID, STUDENTS_CLASSES.CLASS_ID)
                .values(studentId, classId)
                .execute();

        if (result != 1) {
            throw new RuntimeException("Student not inserted");
        }
    }
}

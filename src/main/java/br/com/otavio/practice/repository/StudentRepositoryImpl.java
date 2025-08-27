package br.com.otavio.practice.repository;

import br.com.otavio.practice.public_.tables.records.StudentsRecord;
import org.jooq.DSLContext;
import org.jooq.Record2;
import org.jooq.Record7;
import org.jooq.Result;
import org.jooq.impl.DSL;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

import static br.com.otavio.practice.public_.tables.Classes.CLASSES;
import static br.com.otavio.practice.public_.tables.Students.STUDENTS;
import static br.com.otavio.practice.public_.tables.StudentsClasses.STUDENTS_CLASSES;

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
    public List<StudentsRecord> findByIds(List<Long> ids) {
        return context
                .selectFrom(STUDENTS)
                .where(STUDENTS.ID.in(ids))
                .fetch();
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

    @Override
    public Result<Record7<Long, String, LocalDate, Long, String, Short, Integer>> findStudentAndClassesByStudentId(Long studentId) {
        return context
                .select(STUDENTS.ID, STUDENTS.NAME, STUDENTS.DOB,
                        CLASSES.ID, CLASSES.NAME, CLASSES.TOTAL_HOURS, CLASSES.CLASSROOM_ID)
                .from(STUDENTS)
                .join(STUDENTS_CLASSES).on(STUDENTS_CLASSES.STUDENT_ID.eq(STUDENTS.ID))
                .join(CLASSES).on(CLASSES.ID.eq(STUDENTS_CLASSES.CLASS_ID))
                .where(STUDENTS.ID.eq(studentId))
                .fetch();
    }

    @Override
    public Result<Record2<Long, Integer>> getStudentsByNumberOfClasses(Integer numberOfClasses) {
        return context
                .select(STUDENTS.ID, DSL.count(STUDENTS_CLASSES.STUDENT_ID))
                .from(STUDENTS)
                .join(STUDENTS_CLASSES).on(STUDENTS_CLASSES.STUDENT_ID.eq(STUDENTS.ID))
                .groupBy(STUDENTS.ID)
                .having(DSL.count(STUDENTS_CLASSES.STUDENT_ID).gt(numberOfClasses))
                .fetch();
    }
}

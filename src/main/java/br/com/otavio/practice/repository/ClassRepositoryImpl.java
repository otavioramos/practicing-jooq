package br.com.otavio.practice.repository;

import br.com.otavio.practice.public_.tables.records.ClassesRecord;
import br.com.otavio.practice.public_.tables.records.StudentsRecord;
import org.jooq.DSLContext;
import org.springframework.stereotype.Repository;

import java.util.List;

import static br.com.otavio.practice.public_.tables.Classes.CLASSES;
import static br.com.otavio.practice.public_.tables.Students.STUDENTS;
import static br.com.otavio.practice.public_.tables.StudentsClasses.STUDENTS_CLASSES;

@Repository
public class ClassRepositoryImpl implements ClassRepository {

    private final DSLContext context;

    public ClassRepositoryImpl(DSLContext context) {
        this.context = context;
    }

    @Override
    public ClassesRecord findByName(String name) {
        return context
                .selectFrom(CLASSES)
                .where(CLASSES.NAME.eq(name))
                .fetchOne();
    }

    @Override
    public List<StudentsRecord> getStudentsByClassId(Long id) {
        return context
                .select(STUDENTS.fields())
                .from(STUDENTS)
                .join(STUDENTS_CLASSES)
                .on(STUDENTS.ID.eq(STUDENTS_CLASSES.STUDENT_ID))
                .join(CLASSES)
                .on(CLASSES.ID.eq(STUDENTS_CLASSES.CLASS_ID))
                .where(CLASSES.ID.eq(id))
                .fetchInto(StudentsRecord.class);
    }

    @Override
    public void insert(String name, Short totalHours, Integer classroomId) {
        int result = context
                .insertInto(CLASSES, CLASSES.NAME, CLASSES.TOTAL_HOURS, CLASSES.CLASSROOM_ID)
                .values(name, totalHours, classroomId)
                .execute();

        if (result != 1) {
            throw new RuntimeException("Student not inserted");
        }
    }
}

package br.com.otavio.practice.repository;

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
}

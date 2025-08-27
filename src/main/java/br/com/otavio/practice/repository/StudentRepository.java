package br.com.otavio.practice.repository;

import br.com.otavio.practice.public_.tables.records.StudentsRecord;

import java.time.LocalDate;

public interface StudentRepository {

    StudentsRecord findById(Long id);

    StudentsRecord findByName(String name);

    void insert(String name, LocalDate dob);
}

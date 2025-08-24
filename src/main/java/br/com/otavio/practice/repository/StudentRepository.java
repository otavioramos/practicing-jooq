package br.com.otavio.practice.repository;

import br.com.otavio.practice.public_.tables.records.StudentsRecord;

public interface StudentRepository {

    StudentsRecord findById(Long id);
}

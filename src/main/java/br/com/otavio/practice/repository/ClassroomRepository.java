package br.com.otavio.practice.repository;

import br.com.otavio.practice.public_.tables.records.ClassroomRecord;

import java.util.List;

public interface ClassroomRepository {

    void insert(String name, Short capacity, Boolean active);

    ClassroomRecord findByName(String name);

    ClassroomRecord findById(Integer id);

    List<ClassroomRecord> findAll();
}

package br.com.otavio.practice.model.dto;

import java.time.LocalDate;
import java.util.List;

public record StudentClassDTO (Long id, String name, LocalDate dob, List<ClassDTO> classes) {}

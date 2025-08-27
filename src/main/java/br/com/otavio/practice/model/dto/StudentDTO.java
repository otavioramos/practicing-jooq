package br.com.otavio.practice.model.dto;

import java.time.LocalDate;

public record StudentDTO(Long id, String name, LocalDate dob) {
}

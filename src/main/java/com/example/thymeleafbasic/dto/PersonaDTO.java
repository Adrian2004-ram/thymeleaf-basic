package com.example.thymeleafbasic.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PersonaDTO {

    private String nombre;
    private String apellido1;
    private String apellido2;
    private LocalDate fechaNacimiento;

}

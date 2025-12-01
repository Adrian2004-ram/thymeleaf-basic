package com.example.thymeleafbasic.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SaludoDTO {
    // DTO = Data Onject, subcategoría de Beans o POJOs
    // para recibir y enviar datos a la vista (capa view)
    private String nombre;
    private String idioma;
}

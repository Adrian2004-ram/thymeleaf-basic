package com.example.thymeleafbasic.dto;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CalendarRequesDTO {

    @NotEmpty
    private String mes;
    @NotEmpty
    private int anio;


}

package com.example.thymeleafbasic.dto;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CuadraticaDTO {

    private BigDecimal a;
    private BigDecimal b;
    private BigDecimal c;

    private BigDecimal raiz1;
    private BigDecimal raiz2;


}

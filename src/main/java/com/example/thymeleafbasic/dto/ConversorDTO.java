package com.example.thymeleafbasic.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ConversorDTO {

    private double dolar;
    private double euro;
    private final double valorDeCambio = 0.86;

}

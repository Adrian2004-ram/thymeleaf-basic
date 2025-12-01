package com.example.thymeleafbasic.control;

import com.example.thymeleafbasic.dto.CalculadoraDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@Slf4j
public class CalculadoraController {

    @GetMapping("/notas")
    public String notas(Model model) {

        // creo calculadoraDTO vacia con @NoArgsConstructor
        CalculadoraDTO calculadoraDTO = new CalculadoraDTO();

        model.addAttribute("calculadoraDTO", calculadoraDTO);

        return "notas";

    }

    @PostMapping("/notas")
    public String notasSubmit(Model model,  CalculadoraDTO calculadoraDTO) {

        double n1 = calculadoraDTO.getNota1();
        double n2 = calculadoraDTO.getNota2();
        double n3 = calculadoraDTO.getNota3();

        double media = (n1 + n2 + n3)  / 3;

        model.addAttribute("media", media);

        return "notas";

    }

}

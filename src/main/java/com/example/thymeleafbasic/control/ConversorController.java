package com.example.thymeleafbasic.control;

import com.example.thymeleafbasic.dto.ConversorDTO;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ConversorController {

    @GetMapping("/conversor")
    public String conversor(Model model) {

        model.addAttribute("conversorDTO", new ConversorDTO());

        return "conversor";
    }

    @PostMapping("/conversor")
    public String conversor(@ModelAttribute ConversorDTO conversorDTO, Model model) {

        double convesion = conversorDTO.getDolar() * conversorDTO.getValorDeCambio();

        conversorDTO.setEuro(convesion);

        String resultFormateado = String.format("%.2f", convesion);

        model.addAttribute("convesion", resultFormateado);

        return "conversor";

    }

}

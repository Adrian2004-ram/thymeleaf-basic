package com.example.thymeleafbasic.control;

import com.example.thymeleafbasic.dto.TablaMultiDTO;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;


@Controller
public class TablaMultiController {

    @GetMapping("/tablaMultiplicar")
    public String tablaMultiplicar(Model model) {

        TablaMultiDTO tablaMultiDTO = new TablaMultiDTO();

        model.addAttribute("tablaMultiDTO", tablaMultiDTO);

        return "tablaMultiplicar";
    }

    @PostMapping("/tablaMultiplicar")
    public String darTablaMultiplicar(@ModelAttribute("tablaMultiDTO") TablaMultiDTO tablaMultiDTO) {



        return "tablaMultiplicar";

    }

}

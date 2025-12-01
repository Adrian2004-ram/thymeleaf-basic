package com.example.thymeleafbasic.control;

import com.example.thymeleafbasic.dto.SaludoDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@Slf4j
public class SaludoController {

    // ENDPOINT

    @GetMapping("/saludos")
    public String saludos(Model model) {

        // @ModelAttribute SaludoDTO saludoDTO remplaza a -V
         SaludoDTO saludoDTO = new SaludoDTO();
         model.addAttribute("saludoDTO", saludoDTO);

        return "saludos";

    }

    @PostMapping("/saludos")
    public String saludosSubmit(Model model, @ModelAttribute SaludoDTO saludoDTO) {

        // @ModelAttribute SaludoDTO saludoDTO remplaza a -V
        // SaludoDTO saludoDTO = new SaludoDTO();
        // model.addAttribute("saludosDTO", saludoDTO);

        log.info(saludoDTO.toString());

        String salida = "Idioma no contemplado";

        if ( "es".equals(saludoDTO.getIdioma()) ) {
            salida = "Hola " + saludoDTO.getNombre();
        }
        if ( "en".equals(saludoDTO.getIdioma()) ) {
            salida = "Hello " + saludoDTO.getNombre();
        }
        if ( "fr".equals(saludoDTO.getIdioma()) ) {
            salida = "Bonjour " + saludoDTO.getNombre();
        }

        model.addAttribute("saludos", salida);


        return "saludos";

    }

}

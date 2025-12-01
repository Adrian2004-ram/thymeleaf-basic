package com.example.thymeleafbasic.control;

import com.example.thymeleafbasic.dto.PersonaDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class PersonaController {

    /*
    * Ejercicio 1
    *
    * Crea una aplicación web en Java que muestre tu nombre y
    * tus datos personales por pantalla de tal forma que la
    * apariencia de la página web que muestra el navegador luzca
    * más bonita, mediante la utilización de CSS (utiliza siempre
    * ficheros independientes para CSS para no mezclarlo con HTML)
    *
     */

    @GetMapping("/registrar")
    public String registrar(@ModelAttribute("personaDTO") PersonaDTO personaDTO) {

        return "registrar";
    }

    @PostMapping("/persona")
    public String guardarPersona(@ModelAttribute("personaDTO") PersonaDTO personaDTO) {
        return "persona";
    }


}

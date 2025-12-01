package com.example.thymeleafbasic.control;

import org.springframework.ui.Model;
import com.example.thymeleafbasic.dto.ConfigCarDTO;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ConfigCarController {

    /*
    * Ejercicio 8
    *
    * Realiza un configurador del interior de un vehículo. El usuario puede elegir, mediante un formulario,
    * el color de la tapicería – blanco, negro o berenjena - y el material de las molduras – madera o carbono.
    * Se debe mostrar el interior del coche tal y como lo quiere el usuario.
    *
     */

    @GetMapping("/coche")
    public String coche(@ModelAttribute("configCarDTO")ConfigCarDTO configCarDTO){


        return "coche";
    }

    @PostMapping("/coche")
    public String cochePost(Model model, @ModelAttribute("configCarDTO")ConfigCarDTO configCarDTO){

        String rutaImg = "";

        if(configCarDTO.getMeterial().equals("madera")) {

            if(configCarDTO.getColorTapiceria().equals("blanco")) {

                rutaImg = "/img/maderaBlanco.png";

            } else if (configCarDTO.getColorTapiceria().equals("negro")) {

                rutaImg = "maderaNegro.png";

            } else if (configCarDTO.getColorTapiceria().equals("berenjena")) {

                rutaImg = "maderaBerenjena.png";

            }

        } else if (configCarDTO.getMeterial().equals("carbono")) {

        }

        model.addAttribute("rutaImg", rutaImg);

        return "coche";
    }

}

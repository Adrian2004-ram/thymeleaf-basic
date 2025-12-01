package com.example.thymeleafbasic.control;

import com.example.thymeleafbasic.dto.CalendarRequesDTO;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

@Controller
@RequestMapping("/calendar")
public class CalendarController {


    @GetMapping("")
    public String getCalendarForm(Model model, @ModelAttribute CalendarRequesDTO calenderRequesDTO, Locale locale) {

        List<String> meses = new ArrayList<>();

        Calendar calendar = Calendar.getInstance();

        for (int i=0; i<12; i++) {
            // El calendario lo desplaza a cada mes
            calendar.set(2025, i,1);
            // Añaddes a meses, el nombre del mes en Español
            meses.add(calendar.getDisplayName(Calendar.MONTH, Calendar.LONG_FORMAT, locale));
        }

        model.addAttribute("meses", meses);

        model.addAttribute("calenderRequesDTO", calenderRequesDTO);

        return "calendar";

    }

    @PostMapping("")
    public String postCalendarForm(@ModelAttribute("calenderRequesDTO") CalendarRequesDTO calenderRequesDTO, Model model) {


        return "show-moth";

    }

}

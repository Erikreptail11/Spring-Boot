package com.devtalles.tu_cv_spring_boot.cv.controller;


import com.devtalles.tu_cv_spring_boot.cv.model.Person;
import org.springframework.ui.Model;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;


@Controller
@RequestMapping("/cv")
public class CvController {


    @GetMapping({"/index", "", "/"})
    public String index(Model model) {
        Person person = new Person("Gabriel", "Chaldú", "dev");
        model.addAttribute("name", "Gabriel");
        model.addAttribute("persona", person);
        return "index";
    }
}

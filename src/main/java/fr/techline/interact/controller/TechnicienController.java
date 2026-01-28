package fr.techline.interact.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TechnicienController {

    @GetMapping("/techniciens")
    public String techniciens() {
        return "techniciens";
    }

}

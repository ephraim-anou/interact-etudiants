package fr.techline.interact.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class InterventionController {

    @GetMapping("/interventions")
    public String interventions() {
        return "interventions";
    }

}

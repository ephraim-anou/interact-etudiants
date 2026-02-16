package fr.techline.interact.controller;

import fr.techline.interact.domain.Intervention;
import fr.techline.interact.service.InterventionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/interventions")
public class InterventionController {

    private final InterventionService interventionService;

    // Injection du service
    public InterventionController(InterventionService interventionService) {
        this.interventionService = interventionService;
    }


















    // 1. Afficher la liste des interventions (GET /interventions)
    @GetMapping
    public String list(Model model) {
        model.addAttribute("interventions", interventionService.getAll());
        return "interventions/list"; // Nom de ta vue HTML
    }



    // 2. Afficher le détail (GET /interventions/{id})
    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("intervention", interventionService.getById(id).orElse(null));
        return "interventions/detail";
    }

    // 3. Formulaire de création (GET /interventions/new)
    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("intervention", new Intervention());
        return "interventions/form";
    }

    // 4. Enregistrer (POST /interventions)
    @PostMapping
    public String save(@ModelAttribute Intervention intervention) {
        interventionService.save(intervention);
        return "redirect:/interventions"; // Redirection vers la liste
    }

    // 5. Supprimer (GET /interventions/{id}/delete)
    @GetMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        interventionService.delete(id);
        return "redirect:/interventions";
    }
}
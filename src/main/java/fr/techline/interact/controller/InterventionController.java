package fr.techline.interact.controller;

import fr.techline.interact.domain.Intervention;
import fr.techline.interact.domain.StatutIntervention;
import fr.techline.interact.service.ClientService;
import fr.techline.interact.service.InterventionService;
import fr.techline.interact.service.TechnicienService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/interventions")
public class InterventionController {

    private final InterventionService interventionService;
    private final ClientService clientService;
    private final TechnicienService technicienService;

    public InterventionController(InterventionService interventionService,
                                  ClientService clientService,
                                  TechnicienService technicienService) {
        this.interventionService = interventionService;
        this.clientService = clientService;
        this.technicienService = technicienService;
    }

    @GetMapping
    public String list(@RequestParam(required = false) StatutIntervention statut, Model model) {
        if (statut != null) {
            model.addAttribute("interventions", interventionService.getByStatut(statut));
        } else {
            model.addAttribute("interventions", interventionService.getAll());
        }
        model.addAttribute("statuts", StatutIntervention.values());
        model.addAttribute("statutSelectionne", statut);
        return "interventions/list";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("intervention", interventionService.getById(id).orElse(null));
        return "interventions/detail";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("intervention", new Intervention());
        model.addAttribute("clients", clientService.getAll());
        model.addAttribute("techniciens", technicienService.getAll());
        return "interventions/form";
    }

    @PostMapping
    public String save(@ModelAttribute Intervention intervention) {
        interventionService.save(intervention);
        return "redirect:/interventions";
    }

    @GetMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        interventionService.delete(id);
        return "redirect:/interventions";
    }
}
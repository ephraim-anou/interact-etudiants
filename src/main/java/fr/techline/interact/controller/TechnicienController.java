package fr.techline.interact.controller;

import fr.techline.interact.domain.Technicien;
import fr.techline.interact.service.TechnicienService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/techniciens") // Toutes les routes commenceront par /techniciens
public class TechnicienController {

    private final TechnicienService technicienService;

    // Injection du service par le constructeur
    public TechnicienController(TechnicienService technicienService) {
        this.technicienService = technicienService;
    }

    // 1. Afficher la liste (GET /techniciens)
    @GetMapping
    public String list(Model model) {
        // Envoie la liste des techniciens au HTML
        model.addAttribute("techniciens", technicienService.getAll());
        return "techniciens/list";
    }

    // 2. Afficher le formulaire de création (GET /techniciens/new)
    @GetMapping("/new")
    public String createForm(Model model) {
        // Envoie un objet vide pour le th:object du formulaire
        model.addAttribute("technicien", new Technicien());
        return "techniciens/form";
    }

    // 3. Sauvegarder un technicien (POST /techniciens)
    @PostMapping
    public String save(@ModelAttribute Technicien technicien) {
        technicienService.save(technicien);
        return "redirect:/techniciens"; // Redirection vers la liste
    }

    // 4. Supprimer un technicien (GET /techniciens/{id}/delete)
    @GetMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        technicienService.delete(id);
        return "redirect:/techniciens";
    }

}

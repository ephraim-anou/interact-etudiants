package fr.techline.interact.controller;

import fr.techline.interact.domain.Client;
import fr.techline.interact.service.ClientService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/clients")
public class ClientController {

    private final ClientService clientService;

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    // Afficher la liste des clients
    @GetMapping
    public String list(Model model) {
        model.addAttribute("clients", clientService.getAll());
        return "clients/list";
    }

    // Afficher le formulaire d'ajout
    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("client", new Client());
        return "clients/form";
    }

    // Enregistrer un nouveau client (POST)
    @PostMapping
    public String save(@ModelAttribute Client client) {
        clientService.save(client);
        return "redirect:/clients"; // Redirige vers la liste après succès
    }

    // Supprimer un client
    @GetMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        clientService.delete(id);
        return "redirect:/clients";
    }
}
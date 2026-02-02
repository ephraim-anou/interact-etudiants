package fr.techline.interact.controller;

import fr.techline.interact.domain.Client;
import fr.techline.interact.service.ClientService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ClientController {

    private final ClientService clientService = new ClientService();

    @GetMapping("/clients")
    public String listClients(Model model) {
        model.addAttribute("clients", clientService.getAll());
        return "clients/list";
    }

    @GetMapping("/clients/{id}")
    public String detailClient(@PathVariable Long id, Model model) {
        model.addAttribute("client", clientService.getById(id));
        return "clients/detail";
    }

    @GetMapping("/clients/new")
    public String newClient(Model model) {

        model.addAttribute("client", new Client());
        return "clients/form";

    }

    @PostMapping("/clients")
    public String saveClient(@Valid @ModelAttribute Client client, BindingResult result, Model model
//            @RequestParam Long id, @RequestParam String nom, @RequestParam String prenom,
//                             @RequestParam String email,
//                             @RequestParam String telephone
    ) {
        if (result.hasErrors()) {
            return "clients/form";
        }
//        Client client = new Client();
//        client.setNom(nom);
//        client.setPrenom(prenom);
//        client.setEmail(email);
//        client.setTelephone(telephone);

        // Possibilité de créer l'objet client et d'initialiser directement ses attributs via le constructeur dédié :
//        Client client = new Client(id, nom, prenom, email, telephone);

        clientService.save(client);
        return "redirect:/clients";
    }

    @GetMapping("/clients/{id}/edit")
    public String editClient(@PathVariable Long id, Model model) {
        model.addAttribute("client", clientService.getById(id));
        return "clients/form";
    }

    @GetMapping("/clients/{id}/delete")
    public String deleteClient(@PathVariable Long id) {
        clientService.delete(id);
        return "redirect:/clients";
    }

}

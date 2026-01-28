package fr.techline.interact.repository;

import fr.techline.interact.domain.Client;

import java.util.ArrayList;
import java.util.List;

public class ClientRepository {

    private final List<Client> clients = new ArrayList<>();
    private Long nextId = 1L;

    public List<Client> findAll() {
        return clients;
    }

    public Client findById(Long id) {
        for (Client c : clients) {
            if (c.getId().equals(id)) {
                return c;
            }
        }
        return null;
    }

    public Client save(Client client) {
        if (client.getId() == null) {
            client.setId(nextId++);
            clients.add(client);
        } else {
            for (Client c : clients) {
                if (c.getId().equals(client.getId())) {
                    c.setNom(client.getNom());
                    c.setPrenom(client.getPrenom());
                    c.setEmail(client.getEmail());
                    c.setTelephone(client.getTelephone());
                    break;
                }
            }
        }
        return client;
    }

    public void deleteById(Long id) {
        clients.removeIf(c -> c.getId().equals(id));
    }

}


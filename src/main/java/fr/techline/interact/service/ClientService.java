package fr.techline.interact.service;

import fr.techline.interact.domain.Client;
import fr.techline.interact.repository.ClientRepository;

import java.util.List;

public class ClientService {

    private final ClientRepository repository = new ClientRepository();

    public List<Client> getAll() {
        return repository.findAll();
    }

    public Client getById(Long id) {
        return repository.findById(id);
    }

    public Client save(Client client) {
        return repository.save(client);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

}
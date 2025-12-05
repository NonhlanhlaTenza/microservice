package com.Falcorp.Microservicee.CoreIdentity.service;

import com.Falcorp.Microservicee.CoreIdentity.model.Client;
import com.Falcorp.Microservicee.CoreIdentity.repository.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ClientService {

    @Autowired
    private ClientRepository clientRepository;

    // Get all clients
    public List<Client> getAllClients() {
        return clientRepository.findAll();
    }

    // Get client by ID
    public Optional<Client> getClientById(UUID id) {
        return clientRepository.findById(id);
    }

    // Create new client
    public Client createClient(Client client) {
        return clientRepository.save(client);
    }

    // Update client
    public Optional<Client> updateClient(UUID id, Client clientDetails) {
        Optional<Client> optionalClient = clientRepository.findById(id);
        if (!optionalClient.isPresent()) {
            return Optional.empty();
        }

        Client client = optionalClient.get();
        client.setFullName(clientDetails.getFullName());
        client.setCellNo(clientDetails.getCellNo());
        client.setEmail(clientDetails.getEmail());
        client.setRole(clientDetails.getRole());
        client.setStatus(clientDetails.getStatus());
        client.setCompanyName(clientDetails.getCompanyName());
        client.setDepartment(clientDetails.getDepartment());

        Client updatedClient = clientRepository.save(client);
        return Optional.of(updatedClient);
    }

    // Delete client
    public boolean deleteClient(UUID id) {
        if (!clientRepository.existsById(id)) {
            return false;
        }
        clientRepository.deleteById(id);
        return true;
    }
}

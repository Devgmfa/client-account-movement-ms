package com.example.PersonClientms.service.impl;

import com.example.PersonClientms.config.ClientEventPublisher;
import com.example.PersonClientms.domain.model.Client;
import com.example.PersonClientms.dto.ClientRequestDTO;
import com.example.PersonClientms.dto.ClientResponseDTO;
import com.example.PersonClientms.exception.ResourceNotFoundException;
import com.example.PersonClientms.repository.ClientRepository;

import com.example.PersonClientms.service.ClientService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class ClientServiceImpl implements ClientService {

    private final ClientRepository clientRepository;

    private final ClientEventPublisher clientEventPublisher;

    public ClientServiceImpl(ClientRepository clientRepository, ClientEventPublisher clientEventPublisher) {

        this.clientRepository = clientRepository;
        this.clientEventPublisher = clientEventPublisher;
    }

    @Override
    public ClientResponseDTO create(ClientRequestDTO request) {
        Client client = new Client();
        client.setName(request.getName());
        client.setGender(request.getGender());
        client.setAge(request.getAge());
        client.setIdentification(request.getIdentification());
        client.setAddress(request.getAddress());
        client.setPhone(request.getPhone());
        client.setPassword(request.getPassword());
        client.setStatus(request.getStatus());
        client.setClientId(UUID.randomUUID().toString().substring(0, 8));

        Client saved = clientRepository.save(client);

        // Publicar evento en la cola RabbitMQ client.queue
        clientEventPublisher.publishClientEvent(toResponseDTO(saved));


        return toResponseDTO(saved);
    }

    @Override
    public ClientResponseDTO getById(Long id) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client not found with id: " + id));
        return toResponseDTO(client);
    }

    @Override
    public List<ClientResponseDTO> getAll() {
        return clientRepository.findAll().stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ClientResponseDTO update(Long id, ClientRequestDTO request) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client not found with id: " + id));

        client.setName(request.getName());
        client.setGender(request.getGender());
        client.setAge(request.getAge());
        client.setIdentification(request.getIdentification());
        client.setAddress(request.getAddress());
        client.setPhone(request.getPhone());
        client.setPassword(request.getPassword());
        client.setStatus(request.getStatus());

        Client updated = clientRepository.save(client);

        // Publica evento en RabbitMQ
        clientEventPublisher.publishClientEvent(toResponseDTO(updated));

        return toResponseDTO(updated);
    }

    @Override
    public void delete(Long id) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client not found with id: " + id));
        clientRepository.delete(client);
    }

    private ClientResponseDTO toResponseDTO(Client client) {
        ClientResponseDTO dto = new ClientResponseDTO();
        dto.setId(client.getId());
        dto.setClientId(client.getClientId());
        dto.setName(client.getName());
        dto.setGender(client.getGender());
        dto.setAge(client.getAge());
        dto.setIdentification(client.getIdentification());
        dto.setAddress(client.getAddress());
        dto.setPhone(client.getPhone());
        dto.setStatus(client.getStatus());
        return dto;
    }
}
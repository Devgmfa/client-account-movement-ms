package com.example.PersonClientms.service;

import com.example.PersonClientms.dto.ClientRequestDTO;
import com.example.PersonClientms.dto.ClientResponseDTO;

import java.util.List;

public interface ClientService {

    ClientResponseDTO create(ClientRequestDTO request);

    ClientResponseDTO getById(Long id);

    List<ClientResponseDTO> getAll();

    ClientResponseDTO update(Long id, ClientRequestDTO request);

    void delete(Long id);
}
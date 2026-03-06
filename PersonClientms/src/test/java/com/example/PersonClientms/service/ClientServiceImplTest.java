package com.example.PersonClientms.service;

import com.example.PersonClientms.domain.model.Client;
import com.example.PersonClientms.dto.ClientRequestDTO;
import com.example.PersonClientms.dto.ClientResponseDTO;
import com.example.PersonClientms.exception.ResourceNotFoundException;
import com.example.PersonClientms.repository.ClientRepository;
import com.example.PersonClientms.service.impl.ClientServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import com.example.PersonClientms.config.ClientEventPublisher;

@ExtendWith(MockitoExtension.class)
class ClientServiceImplTest {

    @Mock
    private ClientRepository clientRepository;

    // Mockito  ignora la llamada a publishClientEvent
    @Mock
    private ClientEventPublisher clientEventPublisher;

    @InjectMocks
    private ClientServiceImpl clientService;

    private Client client;

    private ClientRequestDTO requestDTO;

    @BeforeEach
    void setUp() {
        client = new Client();
        client.setId(1L);
        client.setClientId("CL1");
        client.setName("Jose Lema");
        client.setGender("Male");
        client.setAge(30);
        client.setIdentification("123");
        client.setAddress("Otavalo sn y principal");
        client.setPhone("098254785");
        client.setPassword("1234");
        client.setStatus(true);

        requestDTO = new ClientRequestDTO();
        requestDTO.setName("Jose Lema");
        requestDTO.setGender("Male");
        requestDTO.setAge(30);
        requestDTO.setIdentification("123");
        requestDTO.setAddress("Otavalo sn y principal");
        requestDTO.setPhone("098254785");
        requestDTO.setPassword("1234");
        requestDTO.setStatus(true);
    }

    @Test
    @DisplayName("shouldCreateClient")
    void shouldCreateClient() {
        when(clientRepository.save(any(Client.class))).thenReturn(client);

        ClientResponseDTO response = clientService.create(requestDTO);

        assertNotNull(response);
        assertEquals("Jose Lema", response.getName());
        verify(clientRepository, times(1)).save(any(Client.class));
    }

    @Test
    @DisplayName("shouldGetClientById")
    void shouldGetClientById() {
        when(clientRepository.findById(1L)).thenReturn(Optional.of(client));

        ClientResponseDTO response = clientService.getById(1L);

        assertNotNull(response);
        assertEquals("Jose Lema", response.getName());
    }

    @Test
    @DisplayName("shouldThrowExceptionWhenClientNotFound")
    void shouldThrowExceptionWhenClientNotFound() {
        when(clientRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> clientService.getById(99L));
    }
}
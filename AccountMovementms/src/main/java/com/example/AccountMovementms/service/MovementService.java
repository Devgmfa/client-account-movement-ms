package com.example.AccountMovementms.service;

import com.example.AccountMovementms.dto.MovementRequestDTO;
import com.example.AccountMovementms.dto.MovementResponseDTO;
import com.example.AccountMovementms.dto.MovementUpdateDTO;

import java.util.List;

public interface MovementService {

    MovementResponseDTO create(MovementRequestDTO request);

    MovementResponseDTO getById(Long id);

    List<MovementResponseDTO> getAll();

    MovementResponseDTO update(Long id, MovementUpdateDTO  request);
}
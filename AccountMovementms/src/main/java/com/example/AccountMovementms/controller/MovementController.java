package com.example.AccountMovementms.controller;

import com.example.AccountMovementms.dto.MovementRequestDTO;
import com.example.AccountMovementms.dto.MovementResponseDTO;
import com.example.AccountMovementms.dto.MovementUpdateDTO;
import com.example.AccountMovementms.service.MovementService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movimientos")
public class MovementController {

    private final MovementService movementService;

    public MovementController(MovementService movementService) {
        this.movementService = movementService;
    }

    @PostMapping
    public ResponseEntity<MovementResponseDTO> create(@Valid @RequestBody MovementRequestDTO request) {
        return new ResponseEntity<>(movementService.create(request), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<MovementResponseDTO>> getAll() {
        return ResponseEntity.ok(movementService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MovementResponseDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(movementService.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MovementResponseDTO> update(@PathVariable Long id,
                                                      @Valid @RequestBody MovementUpdateDTO request) {
        return ResponseEntity.ok(movementService.update(id, request));
    }
}
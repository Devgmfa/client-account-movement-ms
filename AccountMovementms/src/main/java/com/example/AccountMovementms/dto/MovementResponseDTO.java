package com.example.AccountMovementms.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class MovementResponseDTO {

    private Long id;
    private LocalDateTime date;
    private String movementType;
    private Double amount;
    private Double balance;
    private String accountNumber;
}
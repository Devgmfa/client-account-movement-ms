package com.example.AccountMovementms.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class MovementRequestDTO {

    @NotBlank(message = "Account number is required")
    private String accountNumber;

    //@NotBlank(message = "Movement type is required")
    //private String movementType;

    @NotNull(message = "Amount is required")
    private Double amount;
}
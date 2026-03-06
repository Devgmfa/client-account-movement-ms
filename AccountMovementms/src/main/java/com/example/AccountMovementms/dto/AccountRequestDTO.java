package com.example.AccountMovementms.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AccountRequestDTO {

    @NotBlank(message = "Account number is required")
    private String accountNumber;

    @NotBlank(message = "Account type is required")
    private String accountType;

    @NotNull(message = "Initial balance is required")
    private Double initialBalance;

    @NotNull(message = "Status is required")
    private Boolean status;

    @NotBlank(message = "Client ID is required")
    private String clientId;
}
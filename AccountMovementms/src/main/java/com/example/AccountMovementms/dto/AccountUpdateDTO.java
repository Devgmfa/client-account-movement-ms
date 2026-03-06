package com.example.AccountMovementms.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AccountUpdateDTO {

    @NotBlank(message = "Account type is required")
    private String accountType;

    @NotNull(message = "Status is required")
    private Boolean status;
}
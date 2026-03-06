package com.example.AccountMovementms.dto;

import lombok.Data;

@Data
public class AccountResponseDTO {

    private Long id;
    private String accountNumber;
    private String accountType;
    private Double initialBalance;
    private Double currentBalance;
    private Boolean status;
    private String clientId;
}
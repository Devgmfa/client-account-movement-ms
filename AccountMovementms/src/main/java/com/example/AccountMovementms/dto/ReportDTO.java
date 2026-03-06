package com.example.AccountMovementms.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ReportDTO {

    private LocalDateTime date;
    private String client;
    private String accountNumber;
    private String accountType;
    private Double initialBalance;
    private Boolean status;
    private Double movement;
    private Double availableBalance;
}
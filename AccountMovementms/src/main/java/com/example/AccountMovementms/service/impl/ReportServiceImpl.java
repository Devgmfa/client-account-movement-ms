package com.example.AccountMovementms.service.impl;

import com.example.AccountMovementms.domain.model.Account;
import com.example.AccountMovementms.domain.model.ClientInfo;
import com.example.AccountMovementms.domain.model.Movement;
import com.example.AccountMovementms.dto.ReportDTO;
import com.example.AccountMovementms.exception.ResourceNotFoundException;
import com.example.AccountMovementms.repository.AccountRepository;
import com.example.AccountMovementms.repository.ClientInfoRepository;
import com.example.AccountMovementms.repository.MovementRepository;
import com.example.AccountMovementms.service.ReportService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class ReportServiceImpl implements ReportService {

    private final AccountRepository accountRepository;
    private final MovementRepository movementRepository;
    private final ClientInfoRepository clientInfoRepository;

    public ReportServiceImpl(AccountRepository accountRepository,
                             MovementRepository movementRepository,
                             ClientInfoRepository clientInfoRepository) {
        this.accountRepository = accountRepository;
        this.movementRepository = movementRepository;
        this.clientInfoRepository = clientInfoRepository;
    }

    @Override
    public List<ReportDTO> getReport(String clientId, LocalDateTime startDate, LocalDateTime endDate) {
        ClientInfo clientInfo = clientInfoRepository.findByClientId(clientId)
                .orElseThrow(() -> new ResourceNotFoundException("Client not found with clientId: " + clientId));

        List<Account> accounts = accountRepository.findByClientId(clientId);
        List<ReportDTO> report = new ArrayList<>();

        for (Account account : accounts) {
            List<Movement> movements = movementRepository
                    .findByAccountAndDateBetween(account, startDate, endDate);

            for (Movement movement : movements) {
                ReportDTO dto = new ReportDTO();
                dto.setDate(movement.getDate());
                dto.setClient(clientInfo.getName());
                dto.setAccountNumber(account.getAccountNumber());
                dto.setAccountType(account.getAccountType());
                dto.setInitialBalance(account.getInitialBalance());
                dto.setStatus(account.getStatus());
                dto.setMovement(movement.getAmount());
                dto.setAvailableBalance(movement.getBalance());
                report.add(dto);
            }
        }

        return report;
    }
}
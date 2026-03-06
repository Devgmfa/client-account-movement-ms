package com.example.AccountMovementms.service.impl;

import com.example.AccountMovementms.domain.model.Account;
import com.example.AccountMovementms.dto.AccountRequestDTO;
import com.example.AccountMovementms.dto.AccountResponseDTO;
import com.example.AccountMovementms.dto.AccountUpdateDTO;
import com.example.AccountMovementms.exception.ResourceNotFoundException;
import com.example.AccountMovementms.repository.AccountRepository;
import com.example.AccountMovementms.service.AccountService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;

    public AccountServiceImpl(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    public AccountResponseDTO create(AccountRequestDTO request) {
        Account account = new Account();
        account.setAccountNumber(request.getAccountNumber());
        account.setAccountType(request.getAccountType());
        account.setInitialBalance(request.getInitialBalance());
        account.setCurrentBalance(request.getInitialBalance());
        account.setStatus(request.getStatus());
        account.setClientId(request.getClientId());

        Account saved = accountRepository.save(account);
        return toResponseDTO(saved);
    }

    @Override
    public AccountResponseDTO getById(Long id) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found with id: " + id));
        return toResponseDTO(account);
    }

    @Override
    public List<AccountResponseDTO> getAll() {
        return accountRepository.findAll().stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public AccountResponseDTO update(Long id, AccountUpdateDTO  request) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found with id: " + id));

        // solo se permite actualziar tipo de cuenta y status ya que los otros campos no se deberian actualizar.
        account.setAccountType(request.getAccountType());
        account.setStatus(request.getStatus());

        Account updated = accountRepository.save(account);
        return toResponseDTO(updated);
    }

    private AccountResponseDTO toResponseDTO(Account account) {
        AccountResponseDTO dto = new AccountResponseDTO();
        dto.setId(account.getId());
        dto.setAccountNumber(account.getAccountNumber());
        dto.setAccountType(account.getAccountType());
        dto.setInitialBalance(account.getInitialBalance());
        dto.setCurrentBalance(account.getCurrentBalance());
        dto.setStatus(account.getStatus());
        dto.setClientId(account.getClientId());
        return dto;
    }
}
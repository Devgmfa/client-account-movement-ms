package com.example.AccountMovementms.service;

import com.example.AccountMovementms.dto.AccountRequestDTO;
import com.example.AccountMovementms.dto.AccountResponseDTO;
import com.example.AccountMovementms.dto.AccountUpdateDTO;
import java.util.List;

public interface AccountService {

    AccountResponseDTO create(AccountRequestDTO request);

    AccountResponseDTO getById(Long id);

    List<AccountResponseDTO> getAll();

    AccountResponseDTO update(Long id, AccountUpdateDTO   request);
}
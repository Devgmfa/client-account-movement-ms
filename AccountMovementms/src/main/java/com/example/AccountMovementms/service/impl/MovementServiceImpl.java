package com.example.AccountMovementms.service.impl;

import com.example.AccountMovementms.domain.model.Account;
import com.example.AccountMovementms.domain.model.Movement;
import com.example.AccountMovementms.dto.MovementRequestDTO;
import com.example.AccountMovementms.dto.MovementResponseDTO;
import com.example.AccountMovementms.dto.MovementUpdateDTO;
import com.example.AccountMovementms.exception.InsufficientBalanceException;
import com.example.AccountMovementms.exception.ResourceNotFoundException;
import com.example.AccountMovementms.repository.AccountRepository;
import com.example.AccountMovementms.repository.MovementRepository;
import com.example.AccountMovementms.service.MovementService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class MovementServiceImpl implements MovementService {

    private final MovementRepository movementRepository;
    private final AccountRepository accountRepository;

    public MovementServiceImpl(MovementRepository movementRepository, AccountRepository accountRepository) {
        this.movementRepository = movementRepository;
        this.accountRepository = accountRepository;
    }

    @Override
    public MovementResponseDTO create(MovementRequestDTO request) {
        //Account account = accountRepository.findById(Long.valueOf(request.getAccountNumber()))
        //        .orElseThrow(() -> new ResourceNotFoundException("Account not found"));

        Account account = accountRepository.findByAccountNumber(request.getAccountNumber())
                .orElseThrow(() -> new ResourceNotFoundException("Account not found with number: " + request.getAccountNumber()));

        // F3: valida si tiene saldo
        if (request.getAmount() < 0 && account.getCurrentBalance() + request.getAmount() < 0) {
            throw new InsufficientBalanceException();
        }

        Movement movement = new Movement();
        movement.setDate(LocalDateTime.now());
        //movement.setMovementType(request.getMovementType());
        movement.setMovementType(request.getAmount() >= 0 ? "Deposito" : "Retiro");
        movement.setAmount(request.getAmount());
        movement.setBalance(account.getCurrentBalance() + request.getAmount());
        movement.setAccount(account);

        Movement saved = movementRepository.save(movement);

        //account balance
        account.setCurrentBalance(account.getCurrentBalance() + request.getAmount());
        accountRepository.save(account);

        return toResponseDTO(saved);
    }

    @Override
    public MovementResponseDTO getById(Long id) {
        Movement movement = movementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movement not found with id: " + id));
        return toResponseDTO(movement);
    }

    @Override
    public List<MovementResponseDTO> getAll() {
        return movementRepository.findAll().stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public MovementResponseDTO update(Long id, MovementUpdateDTO  request) {
        Movement movement = movementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movement not found with id: " + id));

        Account account = movement.getAccount();

        // F3: valida si tiene saldo -- resto  movement.getAmount() para devolver el saldo del movimiento aplicado cunado se creo
        if (request.getAmount() < 0 && ( account.getCurrentBalance() - movement.getAmount() ) + request.getAmount() < 0) {
            throw new InsufficientBalanceException();
        }

        //movement.setMovementType(request.getMovementType());
        movement.setMovementType(request.getAmount() >= 0 ? "Deposito" : "Retiro");
        movement.setAmount(request.getAmount());
        movementRepository.save(movement);

        Double  lastBalance = recalculateBalances(account, movement);

        account.setCurrentBalance(lastBalance);
        accountRepository.save(account);

        //Vuelvo a traer el movement porque el que tenia en memoria tenia errado el balance.
        Movement updated = movementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movement not found with id: " + id));

        return toResponseDTO(updated);
    }

    private MovementResponseDTO toResponseDTO(Movement movement) {
        MovementResponseDTO dto = new MovementResponseDTO();
        dto.setId(movement.getId());
        dto.setDate(movement.getDate());
        dto.setMovementType(movement.getMovementType());
        dto.setAmount(movement.getAmount());
        dto.setBalance(movement.getBalance());
        dto.setAccountNumber(movement.getAccount().getAccountNumber());
        return dto;
    }

    private Double recalculateBalances(Account account, Movement editedMovement) {
        Optional<Movement> previousMovement = movementRepository
                .findTopByAccountAndDateBeforeOrderByDateDesc(account, editedMovement.getDate());

        Double balance;
        if (previousMovement.isPresent()) {
            balance = previousMovement.get().getBalance();
        } else {
            balance = account.getInitialBalance();
        }

        List<Movement> movements = movementRepository
                .findByAccountAndDateGreaterThanEqualOrderByDateAsc(account, editedMovement.getDate());

        for (Movement mov : movements) {
            balance += mov.getAmount();
            mov.setBalance(balance);
            movementRepository.save(mov);
        }

        return balance;
    }
}
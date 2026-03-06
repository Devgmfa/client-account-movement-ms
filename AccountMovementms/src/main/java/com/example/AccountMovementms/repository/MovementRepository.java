package com.example.AccountMovementms.repository;

import com.example.AccountMovementms.domain.model.Movement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.*;
import com.example.AccountMovementms.domain.model.Account;


@Repository
public interface MovementRepository extends JpaRepository<Movement, Long> {

    //movimientos a recalcular
    List<Movement> findByAccountAndDateGreaterThanEqualOrderByDateAsc(Account account, LocalDateTime date);
    //saldo anterior al editado
    Optional<Movement> findTopByAccountAndDateBeforeOrderByDateDesc(Account account, LocalDateTime date);

    // Report f4: movimientos de una cuenta en un rango de fechas.
    List<Movement> findByAccountAndDateBetween(Account account, LocalDateTime startDate, LocalDateTime endDate);
}
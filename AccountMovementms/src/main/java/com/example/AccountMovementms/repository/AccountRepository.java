package com.example.AccountMovementms.repository;

import com.example.AccountMovementms.domain.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {

    Optional<Account> findByAccountNumber(String accountNumber);

    // Report f4:cuentas de un cliente
    List<Account> findByClientId(String clientId);
}
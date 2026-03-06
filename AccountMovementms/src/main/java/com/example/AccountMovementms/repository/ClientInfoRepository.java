package com.example.AccountMovementms.repository;

import com.example.AccountMovementms.domain.model.ClientInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClientInfoRepository extends JpaRepository<ClientInfo, Long> {

    Optional<ClientInfo> findByClientId(String clientId);
}
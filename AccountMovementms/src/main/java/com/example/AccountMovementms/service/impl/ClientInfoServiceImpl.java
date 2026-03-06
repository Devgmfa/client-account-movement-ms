package com.example.AccountMovementms.service.impl;

import com.example.AccountMovementms.domain.model.ClientInfo;
import com.example.AccountMovementms.repository.ClientInfoRepository;
import com.example.AccountMovementms.service.ClientInfoService;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Optional;

@Service
public class ClientInfoServiceImpl implements ClientInfoService {

    private final ClientInfoRepository clientInfoRepository;

    public ClientInfoServiceImpl(ClientInfoRepository clientInfoRepository) {
        this.clientInfoRepository = clientInfoRepository;
    }

    @Override
    public void saveOrUpdate(Map<String, Object> clientData) {
        String clientId = (String) clientData.get("clientId");

        Optional<ClientInfo> existing = clientInfoRepository.findByClientId(clientId);

        ClientInfo clientInfo;
        if (existing.isPresent()) {
            clientInfo = existing.get();
        } else {
            clientInfo = new ClientInfo();
            clientInfo.setClientId(clientId);
        }

        clientInfo.setName((String) clientData.get("name"));
        clientInfo.setGender((String) clientData.get("gender"));
        clientInfo.setAge((Integer) clientData.get("age"));
        clientInfo.setIdentification((String) clientData.get("identification"));
        clientInfo.setAddress((String) clientData.get("address"));
        clientInfo.setPhone((String) clientData.get("phone"));
        clientInfo.setStatus((Boolean) clientData.get("status"));

        clientInfoRepository.save(clientInfo);
    }
}
package com.example.AccountMovementms;

import com.example.AccountMovementms.domain.model.Account;
import com.example.AccountMovementms.repository.AccountRepository;
import com.example.AccountMovementms.repository.MovementRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.http.MediaType;

//Statics
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.junit.jupiter.api.Assertions.assertEquals;


@SpringBootTest
@AutoConfigureMockMvc
public class MovementIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private MovementRepository movementRepository;

    @BeforeEach
    void setUp() {
        Account account = new Account();
        account.setAccountNumber("478758");
        account.setAccountType("Ahorros");
        account.setInitialBalance(8500.0);
        account.setCurrentBalance(8500.0);
        account.setStatus(true);
        account.setClientId("CL1");
        accountRepository.save(account);
    }

    @Test
    void createMove_updBalance_OkTest() throws Exception {
        mockMvc.perform(post("/api/movimientos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"accountNumber\":\"478758\",\"amount\":-575}"))
                .andExpect(status().isCreated());

        Account account = accountRepository.findByAccountNumber("478758").get();
        assertEquals(7925.0, account.getCurrentBalance());
    }

    @Test
    void createMovement_insufficientBalance_shouldReturn400() throws Exception {
        mockMvc.perform(post("/api/movimientos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"accountNumber\":\"478758\",\"amount\":-9000}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Saldo no disponible"));
    }

    @AfterEach
    void tearDown() {
        movementRepository.deleteAll();
        accountRepository.deleteAll();
    }
}

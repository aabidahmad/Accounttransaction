package com.Accounttransaction.controller;

import com.Accounttransaction.entity.Wallet;
import com.Accounttransaction.repository.WalletRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.UUID;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class WalletControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    WalletRepository walletRepository;

    @Test
    void testDepositEndpoint() throws Exception {
        UUID walletId = UUID.randomUUID();

        // Insert wallet in DB
        Wallet wallet = new Wallet();
        wallet.setWalletId(walletId);
        wallet.setBalance(BigDecimal.valueOf(1000));
        Wallet save = walletRepository.save(wallet);
        String walletId1 = "c1f6b6a2-9d5a-4d31-90c5-7b7a8c2e9f11";
        String requestJson = """
        {
            "walletId": "{{walletId1}}",
            "operationType": "DEPOSIT",

        }
        """.formatted(walletId);

        mockMvc.perform(post("http://localhost:8080/api/v1/wallet")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson))
                .andDo(print())
                .andExpect(status().isOk());
    }

    @Test
    void testGetBalanceEndpoint() throws Exception {
        String walletId = "c1f6b6a2-9d5a-4d31-90c5-7b7a8c2e9f11";

        mockMvc.perform(get("http://localhost:8080/api/v1/wallet/{walletId}", walletId)
                        .accept(MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isOk());
    }
}

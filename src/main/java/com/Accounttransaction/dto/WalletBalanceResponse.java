package com.Accounttransaction.dto;

import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class WalletBalanceResponse {
    UUID walletId;
    BigDecimal balance;


}

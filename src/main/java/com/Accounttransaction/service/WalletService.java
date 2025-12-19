package com.Accounttransaction.service;

import com.Accounttransaction.dto.OperationType;
import com.Accounttransaction.dto.WalletBalanceResponse;
import com.Accounttransaction.dto.WalletRequest;
import com.Accounttransaction.entity.Wallet;
import com.Accounttransaction.exception.InsufficientFundsException;
import com.Accounttransaction.exception.WalletNotFoundException;
import com.Accounttransaction.repository.WalletRepository;
import jakarta.persistence.OptimisticLockException;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Recover;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class WalletService {

    private final WalletRepository walletRepository;



    @Retryable(
            retryFor = OptimisticLockException.class,
            maxAttempts = 5,
            backoff = @Backoff(delay = 10)
    )
    @Transactional
    public void processOperation(WalletRequest req){
        Wallet wallet = walletRepository.findById(req.getWalletId()).
                orElseThrow(()-> new WalletNotFoundException());

        if (req.getOperationType() == OperationType.WITHDRAW) {
            if (wallet.getBalance().compareTo(req.getAmount()) < 0) {
                throw new InsufficientFundsException();
            }
            wallet.setBalance(wallet.getBalance().subtract(req.getAmount()));
        } else {
            wallet.setBalance(wallet.getBalance().add(req.getAmount()));
        }

    }

    @Transactional(readOnly = true)
    public WalletBalanceResponse getBalance(UUID walletId) {
        Wallet wallet = walletRepository.findById(walletId)
                .orElseThrow(() -> new WalletNotFoundException());

        return new WalletBalanceResponse(wallet.getWalletId(), wallet.getBalance());
    }

    @Recover
    public void recover(OptimisticLockException ex,
                        WalletRequest request) {
        throw new RuntimeException("Please retry later");
    }
}

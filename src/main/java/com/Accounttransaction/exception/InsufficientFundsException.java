package com.Accounttransaction.exception;

public class InsufficientFundsException extends RuntimeException {
    public InsufficientFundsException(){
        super("Insufficient funds");
    }
}

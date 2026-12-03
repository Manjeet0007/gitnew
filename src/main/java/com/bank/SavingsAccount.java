package com.bank;

public class SavingsAccount extends Account {

    private final double interestRate;

    public SavingsAccount(long accountNumber, Customer owner, double openingBalance, double interestRate) {
        super(accountNumber, owner, openingBalance);
        this.interestRate = interestRate;
    }

    public double calculateInterest() {
        return getBalance() * interestRate / 100;
    }
}

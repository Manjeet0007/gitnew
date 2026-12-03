package com.bank;

public class CurrentAccount extends Account {

    private final String businessName;

    public CurrentAccount(long accountNumber, Customer owner, double openingBalance, String businessName) {
        super(accountNumber, owner, openingBalance);
        this.businessName = businessName;
    }

    public String getBusinessName() {
        return businessName;
    }
}

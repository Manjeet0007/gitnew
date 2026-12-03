package com.bank;

public class Loan {

    private final double principal;
    private final double annualRate;
    private final int years;

    public Loan(double principal, double annualRate, int years) {
        this.principal = principal;
        this.annualRate = annualRate;
        this.years = years;
    }

    public double calculateSimpleInterest() {
        return principal * annualRate * years / 100;
    }
}

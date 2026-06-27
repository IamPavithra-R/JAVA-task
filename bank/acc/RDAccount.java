package com.wipro.bank.acc;

public class RDAccount extends Accounts {

    public RDAccount(int tenure, float principal) {
        super(tenure, principal);
    }

    @Override
    public float calculateAmountDeposited() {
        return principal * tenure * 12;
    }

    @Override
    public float calculateInterest() {

        float p = calculateAmountDeposited();
        float r = rateOfInterest / 100;
        float n = 4;
        float t = tenure / 12.0f;

        return (float)(p * (Math.pow(1 + r / n, n * t) - 1));
    }
}

package com.wipro.bank.acc;

public abstract class Accounts {

    protected int tenure;
    protected float principal;
    protected float rateOfInterest;

    public Accounts(int tenure, float principal) {
        this.tenure = tenure;
        this.principal = principal;
    }

    public void setInterest(int age, String gender) {

        if (gender.equalsIgnoreCase("Male") && age < 60)
            rateOfInterest = 9.8f;

        else if (gender.equalsIgnoreCase("Male"))
            rateOfInterest = 10.5f;

        else if (gender.equalsIgnoreCase("Female") && age < 58)
            rateOfInterest = 10.2f;

        else
            rateOfInterest = 10.8f;
    }

    public float calculateMaturityAmount(float deposited, float interest) {
        return deposited + interest;
    }

    public abstract float calculateInterest();

    public abstract float calculateAmountDeposited();
}
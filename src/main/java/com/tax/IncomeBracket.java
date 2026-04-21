package com.tax;

public abstract class IncomeBracket {
    protected double lowerLimit;
    protected double upperLimit;
    protected double rate;

    public IncomeBracket(double lowerLimit, double upperLimit, double rate) {
        this.lowerLimit = lowerLimit;
        this.upperLimit = upperLimit;
        this.rate = rate;
    }

    public abstract double computeTax(double income);

    public boolean isInBracket(double income) {
        return income >= lowerLimit && income < upperLimit;
    }

    public double getRate() { return rate; }
    public double getLowerLimit() { return lowerLimit; }
    public double getUpperLimit() { return upperLimit; }
}

package com.tax;

public class FlatTaxStrategy implements TaxStrategy {
    private double rate;

    public FlatTaxStrategy(double rate) {
        this.rate = rate;
    }

    @Override
    public double calculate(double income) {
        return income * rate;
    }

    @Override
    public String getStrategyName() {
        return "Flat Tax at " + (rate * 100) + "%";
    }
}

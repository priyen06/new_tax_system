package com.tax;

public class TaxCalculator {
    private TaxStrategy strategy;

    public TaxCalculator(TaxStrategy strategy) {
        this.strategy = strategy;
    }

    public double calculate(TaxPayer payer) {
        return strategy.calculate(payer.getAnnualIncome());
    }

    public void setStrategy(TaxStrategy strategy) {
        this.strategy = strategy;
    }

    public String getStrategyName() {
        return strategy.getStrategyName();
    }
}

package com.tax;

public class ProgressiveTaxStrategy implements TaxStrategy {

    @Override
    public double calculate(double income) {
        double tax = 0;
        if (income > 500000) tax += (income - 500000) * 0.30;
        if (income > 250000) tax += (Math.min(income, 500000) - 250000) * 0.20;
        if (income > 100000) tax += (Math.min(income, 250000) - 100000) * 0.15;
        tax += Math.min(income, 100000) * 0.10;
        return tax;
    }

    @Override
    public String getStrategyName() {
        return "Progressive Tax";
    }
}

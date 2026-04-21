package com.tax;

public interface TaxStrategy {
    double calculate(double income);
    String getStrategyName();
}

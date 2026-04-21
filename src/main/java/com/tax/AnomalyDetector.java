package com.tax;

public class AnomalyDetector {
    private double mean;
    private double stdDev;

    public AnomalyDetector(double mean, double stdDev) {
        this.mean = mean;
        this.stdDev = stdDev;
    }

    public boolean isAnomaly(double income) {
        double z = (income - mean) / stdDev;
        return Math.abs(z) > 2.5;
    }

    public double getZScore(double income) {
        return (income - mean) / stdDev;
    }

    public String analyseIncome(double income) {
        double z = getZScore(income);
        if (Math.abs(z) > 2.5) {
            return "ANOMALY DETECTED - Income: " + income + " | Z-Score: " + z;
        }
        return "Normal Income - Income: " + income + " | Z-Score: " + z;
    }
}

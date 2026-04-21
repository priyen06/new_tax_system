package com.tax;

public class TaxPayer {
    private String id;
    private String name;
    private double annualIncome;
    private String filingStatus;

    public TaxPayer(String id, String name, double annualIncome, String filingStatus) {
        this.id = id;
        this.name = name;
        this.annualIncome = annualIncome;
        this.filingStatus = filingStatus;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public double getAnnualIncome() { return annualIncome; }
    public String getFilingStatus() { return filingStatus; }
}

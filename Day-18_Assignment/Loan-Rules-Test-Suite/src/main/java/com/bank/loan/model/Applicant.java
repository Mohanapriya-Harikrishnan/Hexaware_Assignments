package com.bank.loan.model;

public class Applicant {
    private final int age;
    private final int creditScore;
    private final double monthlyIncome;
    private final double monthlyDebt;
    private final int employmentMonths;
    private final double requestedLoanAmount;

    public Applicant(int age, int creditScore, double monthlyIncome, double monthlyDebt,
                     int employmentMonths, double requestedLoanAmount) {
        this.age = age;
        this.creditScore = creditScore;
        this.monthlyIncome = monthlyIncome;
        this.monthlyDebt = monthlyDebt;
        this.employmentMonths = employmentMonths;
        this.requestedLoanAmount = requestedLoanAmount;
    }

    public int getAge() { return age; }
    public int getCreditScore() { return creditScore; }
    public double getMonthlyIncome() { return monthlyIncome; }
    public double getMonthlyDebt() { return monthlyDebt; }
    public int getEmploymentMonths() { return employmentMonths; }
    public double getRequestedLoanAmount() { return requestedLoanAmount; }
}

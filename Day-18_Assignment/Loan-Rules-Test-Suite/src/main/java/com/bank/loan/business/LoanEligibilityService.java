package com.bank.loan.business;

import com.bank.loan.model.Applicant;

public class LoanEligibilityService {
    public EligibilityDecision evaluate(Applicant applicant) {
        if (applicant == null) {
            throw new IllegalArgumentException("Applicant must not be null");
        }
        validateInput(applicant);

        if (applicant.getAge() < 21 || applicant.getAge() > 65) {
            return EligibilityDecision.REJECTED;
        }
        if (applicant.getMonthlyIncome() < 25000.0) {
            return EligibilityDecision.REJECTED;
        }
        if (applicant.getEmploymentMonths() < 6) {
            return EligibilityDecision.REJECTED;
        }
        if (applicant.getMonthlyDebt() / applicant.getMonthlyIncome() > 0.40) {
            return EligibilityDecision.REJECTED;
        }
        if (applicant.getRequestedLoanAmount() > applicant.getMonthlyIncome() * 120.0) {
            return EligibilityDecision.REJECTED;
        }

        int score = applicant.getCreditScore();
        if (score < 600) {
            return EligibilityDecision.REJECTED;
        }
        if (score < 700) {
            return EligibilityDecision.MANUAL_REVIEW;
        }
        return EligibilityDecision.APPROVED;
    }

    private void validateInput(Applicant applicant) {
        if (applicant.getAge() < 0) {
            throw new IllegalArgumentException("Age cannot be negative");
        }
        if (applicant.getCreditScore() < 300 || applicant.getCreditScore() > 850) {
            throw new IllegalArgumentException("Credit score must be between 300 and 850");
        }
        if (!Double.isFinite(applicant.getMonthlyIncome()) || applicant.getMonthlyIncome() <= 0) {
            throw new IllegalArgumentException("Monthly income must be a positive finite number");
        }
        if (!Double.isFinite(applicant.getMonthlyDebt()) || applicant.getMonthlyDebt() < 0) {
            throw new IllegalArgumentException("Monthly debt must be a non-negative finite number");
        }
        if (applicant.getEmploymentMonths() < 0) {
            throw new IllegalArgumentException("Employment months cannot be negative");
        }
        if (!Double.isFinite(applicant.getRequestedLoanAmount()) || applicant.getRequestedLoanAmount() <= 0) {
            throw new IllegalArgumentException("Requested loan amount must be a positive finite number");
        }
    }
}

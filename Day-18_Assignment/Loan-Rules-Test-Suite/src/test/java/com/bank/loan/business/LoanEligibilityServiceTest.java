package com.bank.loan.business;

import com.bank.loan.model.Applicant;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Loan eligibility business rules")
class LoanEligibilityServiceTest {
    private LoanEligibilityService service;
    private Applicant standardApplicant;

    @BeforeEach
    void setUp() {
        service = new LoanEligibilityService();
        standardApplicant = new Applicant(30, 720, 50000, 10000, 24, 300000);
    }

    @AfterEach
    void tearDown() {
        service = null;
        standardApplicant = null;
    }

    @Test
    @Tag("smoke")
    @DisplayName("Approves an applicant who satisfies every rule")
    void approvesEligibleApplicant() {
        assertEquals(EligibilityDecision.APPROVED, service.evaluate(standardApplicant));
    }

    @ParameterizedTest(name = "credit score {0} produces {1}")
    @CsvSource({
        "300, REJECTED",
        "599, REJECTED",
        "600, MANUAL_REVIEW",
        "699, MANUAL_REVIEW",
        "700, APPROVED",
        "850, APPROVED"
    })
    @Tag("regression")
    @DisplayName("Applies the credit-score bands at their boundaries")
    void appliesCreditScoreBands(int score, EligibilityDecision expected) {
        Applicant applicant = new Applicant(30, score, 50000, 10000, 24, 300000);
        assertEquals(expected, service.evaluate(applicant));
    }

    @ParameterizedTest
    @ValueSource(ints = {20, 66})
    @Tag("regression")
    @DisplayName("Rejects applicants outside the permitted age range")
    void rejectsAgeOutsideRange(int age) {
        Applicant applicant = new Applicant(age, 720, 50000, 10000, 24, 300000);
        assertEquals(EligibilityDecision.REJECTED, service.evaluate(applicant));
    }

    @ParameterizedTest
    @ValueSource(ints = {21, 65})
    @DisplayName("Accepts both age boundaries when all other rules pass")
    void acceptsAgeBoundaries(int age) {
        Applicant applicant = new Applicant(age, 720, 50000, 10000, 24, 300000);
        assertEquals(EligibilityDecision.APPROVED, service.evaluate(applicant));
    }

    @Test
    @Tag("regression")
    @DisplayName("Rejects monthly income just below the minimum")
    void rejectsIncomeBelowMinimum() {
        Applicant applicant = new Applicant(30, 720, 24999.99, 5000, 24, 100000);
        assertEquals(EligibilityDecision.REJECTED, service.evaluate(applicant));
    }

    @Test
    @DisplayName("Accepts monthly income exactly at the minimum")
    void acceptsMinimumIncome() {
        Applicant applicant = new Applicant(30, 720, 25000, 10000, 24, 100000);
        assertEquals(EligibilityDecision.APPROVED, service.evaluate(applicant));
    }

    @Test
    @DisplayName("Rejects employment shorter than six months")
    void rejectsShortEmployment() {
        Applicant applicant = new Applicant(30, 720, 50000, 10000, 5, 300000);
        assertEquals(EligibilityDecision.REJECTED, service.evaluate(applicant));
    }

    @Test
    @DisplayName("Accepts employment of exactly six months")
    void acceptsEmploymentBoundary() {
        Applicant applicant = new Applicant(30, 720, 50000, 10000, 6, 300000);
        assertEquals(EligibilityDecision.APPROVED, service.evaluate(applicant));
    }

    @Test
    @DisplayName("Rejects debt-to-income ratio above forty percent")
    void rejectsHighDebtRatio() {
        Applicant applicant = new Applicant(30, 720, 50000, 20000.01, 24, 300000);
        assertEquals(EligibilityDecision.REJECTED, service.evaluate(applicant));
    }

    @Test
    @DisplayName("Accepts debt-to-income ratio exactly forty percent")
    void acceptsDebtRatioBoundary() {
        Applicant applicant = new Applicant(30, 720, 50000, 20000, 24, 300000);
        assertEquals(EligibilityDecision.APPROVED, service.evaluate(applicant));
    }

    @Test
    @DisplayName("Rejects a requested loan above ten times annual income")
    void rejectsExcessiveLoanAmount() {
        Applicant applicant = new Applicant(30, 720, 50000, 10000, 24, 6000000.01);
        assertEquals(EligibilityDecision.REJECTED, service.evaluate(applicant));
    }

    @Test
    @DisplayName("Accepts a requested loan exactly at ten times annual income")
    void acceptsLoanAmountBoundary() {
        Applicant applicant = new Applicant(30, 720, 50000, 10000, 24, 6000000);
        assertEquals(EligibilityDecision.APPROVED, service.evaluate(applicant));
    }

    @Test
    @DisplayName("Throws for a null applicant")
    void throwsForNullApplicant() {
        assertThrows(IllegalArgumentException.class, () -> service.evaluate(null));
    }

    @Test
    @DisplayName("Throws for a credit score outside the valid input range")
    void throwsForInvalidCreditScore() {
        Applicant applicant = new Applicant(30, 851, 50000, 10000, 24, 300000);
        assertThrows(IllegalArgumentException.class, () -> service.evaluate(applicant));
    }

    @Test
    @DisplayName("Throws for zero monthly income")
    void throwsForZeroIncome() {
        Applicant applicant = new Applicant(30, 720, 0, 0, 24, 300000);
        assertThrows(IllegalArgumentException.class, () -> service.evaluate(applicant));
    }

    @Test
    @DisplayName("Groups related applicant input checks")
    void standardApplicantHasExpectedInputValues() {
        assertAll("standard applicant",
            () -> assertEquals(30, standardApplicant.getAge()),
            () -> assertEquals(720, standardApplicant.getCreditScore()),
            () -> assertEquals(50000, standardApplicant.getMonthlyIncome()),
            () -> assertEquals(10000, standardApplicant.getMonthlyDebt()),
            () -> assertEquals(24, standardApplicant.getEmploymentMonths()),
            () -> assertEquals(300000, standardApplicant.getRequestedLoanAmount())
        );
    }

    @Test
    @Disabled("Demonstration only: disabled because this scenario requires a policy decision on applicants older than 65")
    @DisplayName("Disabled pending policy clarification for age above 65")
    void disabledPolicyClarificationTest() {
        Applicant applicant = new Applicant(70, 720, 50000, 10000, 24, 300000);
        assertEquals(EligibilityDecision.APPROVED, service.evaluate(applicant));
    }
}

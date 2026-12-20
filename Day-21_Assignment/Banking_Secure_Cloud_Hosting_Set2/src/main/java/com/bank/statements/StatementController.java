package com.bank.statements;

import java.time.LocalDate;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StatementController {

    @GetMapping("/api/health")
    public Map<String, String> health() {
        return Map.of("status", "UP", "service", "bank-statement-service");
    }

    // Demonstration payload only. Replace with an authenticated service/repository
    // that retrieves the requesting customer's statements from private MySQL.
    @GetMapping("/api/statements/sample")
    public Map<String, Object> sampleStatement() {
        return Map.of(
            "statementId", "DEMO-0001",
            "accountAlias", "SAMPLE-CUSTOMER",
            "periodEnd", LocalDate.now().toString(),
            "currency", "INR",
            "closingBalance", 12500.00,
            "notice", "Synthetic demonstration data; no real customer information."
        );
    }
}

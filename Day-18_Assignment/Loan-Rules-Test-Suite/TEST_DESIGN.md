# Test-design table — Loan Rules Test Suite

> **Policy assumptions:** The task refers to six loan rules from “Day 11”, but their exact wording was not included. This project makes the following explicit, editable assumptions. Confirm them against your Day 11 material before submitting.

| Rule | Positive tests | Negative tests | Boundary tests | Edge / invalid-input tests |
|---|---|---|---|---|
| 1. Applicant age must be 21–65 inclusive | Age 21 and 65 | Age 20 and 66 | Exact lower and upper limits | Negative age throws `IllegalArgumentException` |
| 2. Monthly income must be at least ₹25,000 | ₹25,000 and above | ₹24,999.99 | Exactly ₹25,000 | Zero, negative, NaN or infinity throws |
| 3. Employment must be at least 6 months | 6 months and above | 5 months | Exactly 6 months | Negative months throws |
| 4. Credit score must be valid and determine the outcome: 300–599 reject, 600–699 manual review, 700–850 approve | 600, 700 and high scores | 300–599 | 599/600 and 699/700 | Below 300 or above 850 throws |
| 5. Debt-to-income ratio must be no more than 40% | 20% and 40% | Above 40% | Exactly 40% | Negative / non-finite debt throws |
| 6. Requested loan must not exceed 10× annual income | At or below the limit | Above the limit | Exactly 10× annual income | Zero, negative or non-finite requested amount throws |

## Test inventory

The JUnit 5 test class contains more than 15 test methods / parameterized invocations and covers:
- `@ParameterizedTest` with `@CsvSource` for credit-score bands.
- `@ParameterizedTest` with `@ValueSource` for age cases.
- `assertThrows` for invalid input.
- `@BeforeEach` / `@AfterEach` fixture lifecycle.
- `@DisplayName`, `assertAll`, `@Tag("smoke")`, `@Tag("regression")`.
- One deliberately disabled test with a policy-clarification reason.

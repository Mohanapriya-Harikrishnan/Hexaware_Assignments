# Set 1 – Review of AI-Generated Developer Outputs

## Business scenario

A software development team has received four outputs from an AI coding assistant. The team should not accept an output only because it looks correct. Each output needs to be checked against requirements, tested and reviewed for security and accuracy.

## 1. Accept / Revise / Reject checklist

| No. | AI-generated output | Decision | Reason |
|---|---|---|---|
| A | A function builds a database query by joining user input directly into SQL text. | **Reject** | This is unsafe because untrusted input can change the meaning of the SQL statement. It can allow SQL injection, including unauthorized data access or modification. |
| B | A summary names a library version that does not exist. | **Revise** | The summary may be useful, but the version information is factually incorrect. Verify the version from the official package registry or project documentation and correct the summary. |
| C | A test suite contains assertions that always pass. | **Reject** | These tests do not verify the actual behaviour. They can create false confidence and allow defects to reach later stages. |
| D | A clear explanation of a pagination algorithm matches the requirement. | **Accept** | The explanation is consistent with the stated requirement. It can be used after a quick technical review and confirmation that the implementation follows it. |

## 2. Checks to run for each output

### A. SQL query built by joining user input – Reject

- **Compile/static check:** Check that the function compiles and review it for unsafe string concatenation.
- **Run check:** Run it against a safe test database using normal and unusual input.
- **Security check:** Try inputs containing quotes, SQL operators and comment characters in a controlled test environment. Confirm that input is treated as data, not executable SQL.
- **Requirement comparison:** Confirm that the query returns the requested records and applies the required filters.
- **Decision:** Do not merge or deploy this version. Replace it with a parameterized query.

### B. Summary with a non-existent library version – Revise

- **Fact check:** Check the version in the official package registry, release notes or the library's official repository.
- **Compile/run check:** If the summary includes installation commands, run them in a clean test environment.
- **Dependency check:** Confirm that the version is compatible with the project's runtime and other dependencies.
- **Requirement comparison:** Check that the summary still explains the correct library and feature.
- **Decision:** Correct the version and re-check any claims that depend on it.

### C. Test suite whose assertions always pass – Reject

- **Compile check:** Confirm that the test suite compiles and is discovered by the test runner.
- **Run check:** Execute the suite and inspect the reported test count and results.
- **Mutation/negative check:** Temporarily introduce a known defect or change an expected value. The relevant test should fail. If it still passes, it is not testing the behaviour properly.
- **Coverage and requirement check:** Map each important requirement to at least one meaningful assertion. Coverage alone is not proof of correctness.
- **Decision:** Replace the ineffective tests with tests that check actual outputs and edge cases.

### D. Correct pagination explanation – Accept

- **Requirement comparison:** Confirm page size, page number or cursor behaviour, ordering, and handling of the final page.
- **Technical review:** Check that the explanation matches the application's API and database behaviour.
- **Compile/run check:** If code accompanies the explanation, compile and execute it.
- **Test check:** Test the first page, middle page, last page, empty result, invalid page number and changing data where relevant.
- **Decision:** Accept the explanation if it remains consistent with the implementation and acceptance criteria.

## 3. Security issue and risk

Output **A** is the clear security issue. Joining raw user input into SQL text can create a SQL injection vulnerability. An attacker may enter specially crafted text that changes the query. Depending on database permissions, this could expose private records, bypass a login check, modify data or delete data.

The recommended control is to use **prepared statements / parameterized queries**. The database driver then sends the SQL structure and the values separately. Input validation and least-privilege database permissions should also be used as additional protections.

## 4. Corrected version or revised prompt

### A. Safer Java version using a parameterized query

The following is an illustrative JDBC example. It assumes a `users` table with an `email` column.

```java
String sql = "SELECT id, email FROM users WHERE email = ?";

try (PreparedStatement statement = connection.prepareStatement(sql)) {
    statement.setString(1, userEmail);

    try (ResultSet resultSet = statement.executeQuery()) {
        while (resultSet.next()) {
            System.out.println(resultSet.getLong("id"));
            System.out.println(resultSet.getString("email"));
        }
    }
}
```

The `?` is a parameter placeholder. The email value is bound separately instead of being inserted into the SQL string. In a real application, return the records through the application's normal response model rather than printing them.

**Revised prompt for an AI coding assistant:**

> Rewrite the database lookup using Java JDBC prepared statements. Do not concatenate user-controlled values into SQL. Preserve the existing query behaviour, use try-with-resources, handle database errors through the project's established error-handling approach, and add tests for normal input, empty input and SQL-injection-style input. Explain why the revised query is safer.

### B. Revised prompt for the inaccurate library summary

> Review the library summary and verify every version number against the official package registry or official release documentation. Do not guess or invent a version. If the version cannot be verified, clearly mark it as unverified and ask for confirmation. Return a corrected summary with the source used for the version check.

### C. Revised prompt for the ineffective test suite

> Rewrite the test suite so that each test checks meaningful expected behaviour. Avoid assertions that are always true or that merely check that no exception occurred when a specific result is required. Include normal cases, boundary cases and invalid-input cases. For each test, state which requirement it verifies. Confirm that a deliberately broken implementation causes at least one relevant test to fail.

### D. Pagination explanation

No correction is required based on the information provided. Before using it, compare the explanation with the actual acceptance criteria and implementation. If the requirement specifies page-number pagination, the explanation should cover page number, page size, stable ordering and the behaviour when a page is out of range. If it specifies cursor pagination, it should explain the cursor and how the next page is located.

## Final review

AI-generated developer output should be treated as a draft, not as automatically correct code. A useful review combines compilation, execution, meaningful tests, requirement comparison, security checks and human review. A result should only be accepted when there is evidence that it is correct and safe for its intended use.

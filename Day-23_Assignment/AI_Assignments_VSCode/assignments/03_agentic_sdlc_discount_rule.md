# Set 1 – Agentic SDLC: Add a Discount Rule to Checkout

## Business scenario

A product team wants an AI agent to help implement a new checkout rule in an existing Java service:

**Buy two eligible items and get 10% off.**

The agent can assist throughout the software development lifecycle, but it must work within repository permissions and team review processes. The discount requirement also needs clarification before implementation: for example, whether the rule applies to every pair of eligible items, whether the cheapest item or the whole pair is discounted, and whether discounts can be combined.

For this assignment, the working assumption is that a customer receives 10% off the eligible pair when the cart contains at least two eligible items. The product owner must confirm the exact business rule before code is merged.

## 1. Agentic SDLC flow

```mermaid
flowchart TD
    A[Requirement received] --> B[Agent reads issue and project guidance]
    B --> C[Analyse existing Java checkout service]
    C --> D[Identify questions and propose acceptance criteria]
    D --> E{Product owner approves interpretation?}
    E -- No --> F[Clarify requirement]
    F --> D
    E -- Yes --> G[Create implementation plan]
    G --> H[Human reviews plan and scope]
    H --> I[Agent edits feature branch]
    I --> J[Agent runs compile, unit and integration tests]
    J --> K{Checks pass?}
    K -- No --> L[Agent reports failures and proposes fixes]
    L --> I
    K -- Yes --> M[Agent prepares code diff and test evidence]
    M --> N[Developer reviews code and security]
    N --> O{Reviewer approves pull request?}
    O -- No --> P[Request changes]
    P --> I
    O -- Yes --> Q[Merge through normal repository process]
    Q --> R[Update technical and user documentation]
    R --> S[Human checks final documentation]
    S --> T[Task completed]
```

## 2. Tools the agent may call

| Tool | Read-only actions | Actions that need approval or restricted permission |
|---|---|---|
| Repository / Git | Read source files, inspect project structure, read issues linked to the change, inspect history and compare branches. | Create a feature branch if not pre-authorized, push changes, open a pull request, merge code or change protected branch settings. |
| Build and test runner | Read build configuration, run compilation, run unit tests and run approved integration tests in a test environment. | Change CI settings, install unapproved dependencies, access secrets, run destructive tests or deploy an artifact. |
| Issue tracker | Read the issue, acceptance criteria, comments and linked requirements. | Change issue status, assign work, edit acceptance criteria or close the issue. |
| Documentation tools | Read existing documentation and style guidance. | Publish or overwrite official documentation without review. |
| Static analysis / security scanner | Run approved static analysis, dependency checks and code-quality tools. | Suppress findings, change security policy or approve a risk exception. |

The agent should use the least privilege needed for the task. Read access should be the default. Write access should be limited to a feature branch and the specific files needed for the change.

## 3. Human-in-the-loop checkpoints

| Checkpoint | What the human reviews | Who approves |
|---|---|---|
| Requirement clarification | Meaning of “buy two”, eligible products, whether multiple pairs qualify, discount calculation, tax treatment and whether offers can be combined. | Product owner / business analyst. |
| Implementation plan | Proposed files, design, edge cases and testing approach. | Technical lead or senior developer. |
| Code and test review | Code quality, correctness, maintainability, security and test quality. | Assigned developer / code reviewer. |
| Pull request merge | CI results, approval rules and change scope. | Authorized repository maintainer, following branch protection policy. |
| Documentation | User-facing explanation and technical notes. | Product owner or documentation owner, with developer review as appropriate. |
| Release decision | Readiness, rollout plan, monitoring and rollback approach. | Release manager / service owner under the team's release process. |

The AI agent can prepare evidence and recommendations, but it should not approve its own work.

## 4. Three key guardrails

### Guardrail 1 – No direct commits to the main branch

The agent may work on an isolated feature branch. It must not push directly to `main`, bypass branch protection or merge its own pull request. A human reviewer must approve the pull request according to repository policy.

### Guardrail 2 – No access to production customer data

The agent should use synthetic or approved test data. It must not query production customer records, payment information or other sensitive data. Secrets and credentials must not be included in prompts, logs or source files.

### Guardrail 3 – Mandatory automated tests before review

The agent must run the relevant build and tests before presenting the change as ready. At minimum, the tests should cover:
- Fewer than two eligible items: no discount.
- Exactly two eligible items: the agreed 10% discount is applied correctly.
- More than two eligible items: behaviour follows the confirmed business rule.
- Ineligible items: no discount is applied to them.
- Empty cart and boundary cases.
- Existing checkout behaviour remains unchanged.

A passing test result does not replace human review. The agent must report the actual commands and outcomes, and must not claim tests passed if they were not run.

## 5. Suggested acceptance criteria and test cases

Before coding, the product owner should confirm the assumptions. Under the working assumption in this assignment:

| Scenario | Expected behaviour |
|---|---|
| Cart has zero eligible items | No discount. |
| Cart has one eligible item | No discount. |
| Cart has exactly two eligible items | Apply 10% to the agreed eligible amount. |
| Cart has more than two eligible items | Apply the rule according to the confirmed pairing policy. |
| Cart contains eligible and ineligible items | Only eligible items contribute to the discount calculation. |
| Cart is empty | Return the normal zero-total result without an error. |
| Existing promotions are present | Follow the approved promotion-combination policy. |

The exact rounding rule, currency precision, tax order and stacking policy must be specified by the business before the feature is considered complete.

## 6. Why this agent is different from a simple chatbot

A simple chatbot mainly responds to a question with text. For example, it might explain how a “buy two, get 10% off” rule could work or provide a sample Java method.

An agentic SDLC assistant can take a sequence of actions using connected tools. It can inspect the repository, understand the existing checkout implementation, read the issue, prepare a plan, edit a feature branch, run tests, inspect failures and prepare a pull request for human review.

The important difference is that the agent can work toward a goal across multiple steps and tools, while keeping track of the task and the results of each action. It does not mean the agent should have unlimited authority. Approval checkpoints and guardrails are needed because an incorrect code change can affect real customers and payments.

## One-page explanation

The Agentic SDLC approach uses an AI agent as a development assistant across the software lifecycle instead of using it only to generate code snippets. For the checkout discount request, the agent first reads the issue and the existing Java service. It then identifies unclear parts of the business requirement and prepares acceptance criteria. The product owner confirms the discount interpretation before implementation starts.

After the requirement is approved, the agent inspects the existing pricing and checkout design and proposes an implementation plan. A technical lead reviews the plan to make sure it fits the project architecture. The agent can then make changes on a feature branch, rather than changing the protected main branch directly.

The agent runs the project's build and relevant tests. Tests should cover carts with fewer than two eligible items, exactly two eligible items, more than two eligible items, ineligible products and existing checkout behaviour. If a test fails, the agent can inspect the failure and propose a correction. It must report the real test result rather than claiming success without evidence.

When the checks pass, the agent prepares a pull request containing the code changes, test results and a short explanation. A developer reviews the diff for correctness, maintainability and security. The authorized maintainer decides whether the pull request can be merged. The agent can also prepare technical documentation, but a responsible person checks it before publication. The release manager or service owner remains responsible for the release decision.

Three important guardrails are used in this workflow: the agent cannot commit directly to the main branch, it cannot access production customer data, and it must run the required tests before presenting the work as ready. These rules reduce the risk of unauthorized changes, privacy exposure and untested code.

The agent is different from a normal chatbot because it can use tools to perform connected tasks and respond to the results of those tasks. It can inspect, edit, test and prepare work products as part of one workflow. However, it is still an assistant rather than the final authority. Humans remain responsible for business decisions, code approval and release approval.

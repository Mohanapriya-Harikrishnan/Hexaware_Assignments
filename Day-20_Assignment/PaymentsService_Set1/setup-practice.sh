#!/usr/bin/env bash
# Run in Git Bash. Creates a new practice repository; does not push online.
set -euo pipefail
cd "$(dirname "$0")"
target="${1:-PaymentsService}"
name="${GIT_TRAINING_NAME:-}"
email="${GIT_TRAINING_EMAIL:-}"
if [[ -z "$name" ]]; then read -r -p "Git name: " name; fi
if [[ -z "$email" ]]; then read -r -p "Git email: " email; fi
[[ -n "$name" && -n "$email" ]] || { echo "Name and email required."; exit 1; }
[[ ! -e "$target" ]] || { echo "Choose a new folder; $target already exists."; exit 1; }
mkdir "$target"
cd "$target"
git init -b main
git config user.name "$name"
git config user.email "$email"
mkdir src tests
cat > .gitignore <<'EOF'
*.class
*.log
target/
out/
build/
.vscode/
.idea/
.env
evidence/
EOF
cat > README.md <<'EOF'
# Payments Service
A Java training project demonstrating payment processing and refund validation.

Compile: javac -d out src/*.java tests/*.java
Run: java -cp out Main
Tests: java -cp out RefundServiceTest

This is an educational example, not a production payments system.
EOF
git add .gitignore README.md
git commit -m "Initialize Java payments project"

cat > src/Payment.java <<'EOF'
import java.math.BigDecimal;

public class Payment {
    private final int paymentId;
    private final BigDecimal amount;

    public Payment(int paymentId, BigDecimal amount) {
        this.paymentId = paymentId;
        this.amount = amount;
    }

    public int getPaymentId() {
        return paymentId;
    }

    public BigDecimal getAmount() {
        return amount;
    }
}
EOF
git add src/Payment.java
git commit -m "Add payment entity with decimal amount"

cat > src/PaymentService.java <<'EOF'
public class PaymentService {
    public void processPayment(Payment payment) {
        System.out.println("Payment successful");
    }
}
EOF
git add src/PaymentService.java
git commit -m "Implement basic payment service"

cat > src/RefundService.java <<'EOF'
import java.math.BigDecimal;

public class RefundService {
    public boolean validateRefund(BigDecimal amount) {
        return amount != null && amount.signum() > 0;
    }
}
EOF
git add src/RefundService.java
git commit -m "Add basic positive refund validation"

cat > src/Main.java <<'EOF'
import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        Payment payment = new Payment(101, new BigDecimal("5000"));
        PaymentService service = new PaymentService();
        service.processPayment(payment);

        RefundService refund = new RefundService();
        System.out.println("Refund valid: " +
                refund.validateRefund(new BigDecimal("1000")));
    }
}
EOF
git add src/Main.java
git commit -m "Add sample payment workflow"
git branch training/base
mkdir evidence
git log --oneline > evidence/01-initial-commits.txt

# Task 2: refund-validation feature.
git switch -c feature/refund-validation
cat > src/RefundService.java <<'EOF'
import java.math.BigDecimal;

public class RefundService {
    public boolean validateRefund(BigDecimal amount) {
        return amount != null && amount.signum() > 0;
    }

    public boolean validateRefund(BigDecimal refundAmount, BigDecimal paymentAmount) {
        return validateRefund(refundAmount)
                && paymentAmount != null
                && paymentAmount.signum() > 0
                && refundAmount.compareTo(paymentAmount) <= 0;
    }
}
EOF
cat > tests/RefundServiceTest.java <<'EOF'
import java.math.BigDecimal;

public class RefundServiceTest {
    static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
        System.out.println("PASS: " + message);
    }

    public static void main(String[] args) {
        RefundService service = new RefundService();
        BigDecimal paid = new BigDecimal("5000.00");
        check(service.validateRefund(new BigDecimal("1000"), paid), "partial refund");
        check(service.validateRefund(new BigDecimal("5000"), paid), "full refund");
        check(!service.validateRefund(new BigDecimal("5000.01"), paid), "excess refund");
        check(!service.validateRefund(BigDecimal.ZERO, paid), "zero refund");
        check(!service.validateRefund(new BigDecimal("-1"), paid), "negative refund");
        check(!service.validateRefund(null, paid), "null refund");
        check(!service.validateRefund(BigDecimal.ONE, null), "null payment");
        check(!service.validateRefund(BigDecimal.ONE, BigDecimal.ZERO), "zero payment");
    }
}
EOF
git add src/RefundService.java tests/RefundServiceTest.java
git commit -m "Validate refunds against original payment and add boundary tests"
# Simulate local integration; remote MR still needs to be created in GitLab.
git switch main
git merge --no-ff feature/refund-validation -m "Merge refund validation locally"

# Task 3: intentionally flawed practice branch only; never merge it.
git switch -c review/sample-peer
cat > src/RefundReviewDraft.java <<'EOF'
import java.math.BigDecimal;

// Review exercise only: intentionally incomplete implementation.
public class RefundReviewDraft {
    public boolean check(BigDecimal amt, BigDecimal p) {
        if (amt.signum() > 0) {
            if (p != null) {
                return true;
            }
        }
        return false;
    }
}
EOF
git add src/RefundReviewDraft.java
git commit -m "Add simulated peer refund review draft"
git switch main

# Task 4: parallel branches from the same base.
git switch -c feature/developer-a
sed -i 's/Payment successful/Payment completed/' src/PaymentService.java
sed -i 's/amount.signum() > 0/amount.compareTo(BigDecimal.ONE) >= 0/' src/RefundService.java
sed -i 's/"5000"/"6000"/' src/Main.java
git add src
git commit -m "Update workflow messages and limits on branch A"
git switch main
git switch -c feature/developer-b
sed -i 's/Payment successful/Payment processed successfully/' src/PaymentService.java
sed -i 's/amount.signum() > 0/amount.compareTo(BigDecimal.TEN) >= 0/' src/RefundService.java
sed -i 's/"5000"/"7000"/' src/Main.java
git add src
git commit -m "Update workflow messages and limits on branch B"
git switch main
git merge --no-ff feature/developer-a -m "Integrate developer A changes"
if git merge feature/developer-b > evidence/02-conflict-output.txt 2>&1; then
    echo "Expected conflicts did not occur"; exit 1
fi
git status --short >> evidence/02-conflict-output.txt
git diff --name-only --diff-filter=U >> evidence/02-conflict-output.txt
[[ "$(git diff --name-only --diff-filter=U | wc -l | tr -d ' ')" == "3" ]]
git diff > evidence/03-conflict-markers.txt
# Keep incoming message and demo amount; retain original positive refund rule.
git checkout --theirs src/PaymentService.java src/Main.java
git show feature/refund-validation:src/RefundService.java > src/RefundService.java
git add src
git commit -m "Resolve three parallel-branch merge conflicts"
git status --short > evidence/04-resolved-status.txt
git show --stat HEAD >> evidence/04-resolved-status.txt

# Task 5: stash a tracked unfinished change, merge urgent hotfix to main.
git switch -c feature/refund-report
sed -i '/public class RefundService {/a\    public void generateRefundReport() {\n        System.out.println("Refund report under development");\n    }\n' src/RefundService.java
git diff > evidence/05-unfinished-change.txt
git stash push -m "Unfinished refund report"
git stash list > evidence/06-stash-list.txt
git switch main
git switch -c hotfix/payment-validation
cat > src/PaymentService.java <<'EOF'
public class PaymentService {
    public void processPayment(Payment payment) {
        if (payment == null || payment.getAmount() == null
                || payment.getAmount().signum() <= 0) {
            System.out.println("Invalid payment");
            return;
        }
        System.out.println("Payment processed successfully");
    }
}
EOF
git add src/PaymentService.java
git commit -m "Hotfix invalid payment amount handling"
git switch main
git merge --no-ff hotfix/payment-validation -m "Integrate urgent payment hotfix"
git switch feature/refund-report
git stash pop > evidence/07-stash-restored.txt
git diff >> evidence/07-stash-restored.txt
git add src/RefundService.java
git commit -m "Add refund report method"
git switch main
git merge --no-ff feature/refund-report -m "Integrate refund report feature"

# Task 6: safe reset on a local training-only branch.
git switch -c demo/reflog-recovery
printf 'Payment audit functionality implemented.\n' > RecoveryDemo.txt
git add RecoveryDemo.txt
git commit -m "Add payment audit demonstration"
git log -3 --oneline > evidence/08-before-reset.txt
[[ -z "$(git status --porcelain)" ]]
git reset --hard HEAD~1 > evidence/09-reset.txt
git log -3 --oneline >> evidence/09-reset.txt
git reflog > evidence/10-reflog.txt
# HEAD@{1} is the just-removed commit, before any other reference movement.
git reset --hard 'HEAD@{1}' > evidence/11-recovered.txt
git log -3 --oneline >> evidence/11-recovered.txt
test -f RecoveryDemo.txt
git switch main
git merge --no-ff demo/reflog-recovery -m "Integrate recovered audit demonstration"
git log --oneline --graph --all --decorate > evidence/12-git-history.txt
git status >> evidence/12-git-history.txt
if command -v javac >/dev/null 2>&1 && command -v java >/dev/null 2>&1; then
    mkdir -p out
    javac -d out src/*.java tests/*.java
    { java -cp out Main; java -cp out RefundServiceTest; } | tee evidence/13-java-output.txt
else
    printf 'Java compiler unavailable. Install a JDK and run the README commands.\n' > evidence/13-java-output.txt
fi
echo "Complete: $target. See evidence/ for real local Git outputs."

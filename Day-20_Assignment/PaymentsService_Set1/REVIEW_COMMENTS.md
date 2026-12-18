# Peer review worksheet

Target sample file: src/RefundReviewDraft.java on review/sample-peer.
This draft is deliberately incomplete and must not be merged. For a real teammate's MR, tailor each comment to their changes.

| Area | Comment |
|---|---|
| Naming | Please rename check to validateRefund, amt to refundAmount and p to paymentAmount so the intent is clear. |
| Logic | Returning true when the original payment is merely non-null allows refunds greater than the payment. Compare the amounts and require a positive original payment. |
| Error handling | Calling amt.signum() without checking null can throw a NullPointerException. Please handle invalid or missing refund amounts before comparison. |
| Tests | Please add tests for valid partial/full refunds, zero, negative, excessive and null amounts. |
| Readability | The nested if blocks can be replaced with guard clauses or a clear boolean expression to reduce nesting. |

Reviewer: __________________
Merge request URL: __________________
Review date: __________________
Real teammate / simulated practice (choose honestly): __________________

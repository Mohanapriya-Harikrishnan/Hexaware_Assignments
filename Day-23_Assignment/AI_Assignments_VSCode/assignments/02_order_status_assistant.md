# Set 1 – Order Status Assistant

## Business scenario

An enterprise wants an AI assistant that helps customer-service agents answer the question, **“Where is my order?”** The assistant should retrieve the latest order information from approved enterprise systems and explain it in a clear way.

The assistant should not guess an order status. It should use verified data, show when information was last updated where possible, and ask for missing details when it cannot identify the order.

## 1. Context map

The assistant needs several kinds of context. Each item should have a clear source.

| Context item | What the assistant needs | Where it comes from |
|---|---|---|
| Goal | Help the customer-service agent provide an accurate order-status update. | Business owner / customer-service process owner. |
| Instructions | Identify the correct order, retrieve its latest status, explain the status in plain language and suggest the next step. | Approved assistant instructions written by the product or service team. |
| Constraints | Do not invent statuses or delivery dates; do not expose another customer's information; follow access permissions; use only approved systems; disclose when data is unavailable or stale. | Security, privacy, legal and operational policies. |
| Examples | Examples of good responses for shipped, processing, delayed, delivered and cancelled orders. | Approved customer-service scripts and reviewed sample conversations. |
| Data | Order ID, order status, items, shipment details, carrier, tracking reference, estimated delivery date and last-updated timestamp. | Order management system (OMS), warehouse system and approved carrier/shipping integration. |
| User/session context | Agent identity, role and the current customer/order being discussed. | Enterprise identity and customer-service application. |

### Example response style

If the system returns `Shipped`, a tracking reference and an estimated delivery date, the assistant could say:

> “Order 78421 has been shipped. The latest carrier update shows that it is in transit, and the current estimated delivery date is 24 December. The tracking reference is available in the order record.”

This is only an example of response wording. The actual answer must use live information returned by the enterprise system.

## 2. Conceptual flow: AI agent → MCP → enterprise data → result → next step

1. A customer-service agent asks, “Where is my order 78421?”
2. The AI agent understands the request and checks that an order identifier is present.
3. The agent uses an MCP client to request the relevant order information from an approved MCP server.
4. The MCP server exposes an approved tool such as `get_order_status`.
5. The tool queries the enterprise order management system using the order ID and the agent's authorized access context.
6. The enterprise system returns the order status, shipment information, estimated delivery date and last-updated time.
7. The MCP server returns the tool result to the AI agent.
8. The AI agent checks the result, explains it in plain language and gives the customer-service agent a suitable next step.
9. If the order is delayed, the assistant may suggest checking the latest carrier scan or following the approved escalation process. It should not promise a new delivery date unless the source provides one.

## 3. MCP components in this design

| MCP component | Role in the design | Example |
|---|---|---|
| MCP Host | The application where the AI assistant runs and where the customer-service agent interacts with it. | Enterprise customer-service desktop application with an AI assistant panel. |
| MCP Client | The component inside the host that manages communication with an MCP server. | An MCP client configured to connect to the Order Information MCP server. |
| MCP Server | Exposes approved order-related capabilities to the AI agent. | Order Information MCP server. |
| Tool | An operation the model can request through the server. | `get_order_status(order_id)`; optionally `get_tracking_events(order_id)`. |
| Resource | Readable context or data exposed by the server. | An order record or an approved order-status policy resource. |

### Example tool and resource design

**Tool: `get_order_status`**

Input:
- `order_id`: the order identifier supplied by the customer-service agent.

Output:
- Order ID
- Current status
- Shipment status, if available
- Estimated delivery date, if available
- Tracking reference, if permitted
- Last-updated timestamp

**Resource: `order-status-policy`**

Contains approved explanations of order states, such as Processing, Packed, Shipped, Out for Delivery, Delivered and Cancelled. This helps the assistant explain statuses consistently.

The tool performs an action or lookup. The resource provides information that can be read as context. Access to both should be controlled by enterprise permissions.

## 4. How poor context affects answer quality

### Missing order ID

If the agent asks “Where is my order?” without providing an order ID or another approved way to identify the order, the assistant may not know which order is meant. It should ask for the order ID or use the approved customer/order selection already present in the service application.

It must not select a random order or assume that the most recent order is the correct one.

### Stale order data

If the OMS or shipping integration has not updated recently, the assistant could report an old status. For example, it might say an order is still in transit even though a newer carrier update says it was delivered.

The assistant should:
- Check and display the data's last-updated time.
- Avoid describing stale information as definitely current.
- Tell the agent that the latest update may not be available.
- Suggest refreshing the approved source or following the escalation process.

### Incorrect or incomplete context

If the order ID is invalid, the agent lacks permission, or tracking information is missing, the assistant should state the limitation clearly. It should not fill the gaps with invented information.

## MCP interaction diagram

```mermaid
sequenceDiagram
    actor Agent as Customer-service agent
    participant Host as MCP Host<br/>Service application
    participant AI as AI assistant
    participant Client as MCP Client
    participant Server as Order MCP Server
    participant OMS as Order Management System

    Agent->>Host: Ask "Where is order 78421?"
    Host->>AI: Send question and authorized session context
    AI->>Client: Request order status
    Client->>Server: Call get_order_status(order_id)
    Server->>OMS: Look up order using authorized access
    OMS-->>Server: Status, ETA, tracking and updated time
    Server-->>Client: Tool result
    Client-->>AI: Return structured result
    AI->>AI: Check completeness and explain status
    AI-->>Host: Draft answer and next step
    Host-->>Agent: Display answer
    Agent->>Agent: Review and respond to customer
```

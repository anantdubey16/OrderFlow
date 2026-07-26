# OrderFlow JIRA Backlog

This backlog is organized like a product-owner-friendly agile plan.

- Each major business capability is a feature/epic.
- Each feature is broken into deliverable stories.
- Stories are sequenced so architecture work comes before implementation work when needed.
- The plan starts from scratch and follows the docs in this repository.
- Use `[ ]` for not started and `[x]` for completed items.

## Status Convention

- `[ ]` Not started
- `[x]` Completed
- You can also use a status line under any epic, feature, or story if you want a more explicit workflow.

Example:

- [ ] Story 2.1.4 - Implement create order API
- [x] Story 2.1.5 - Publish order-created event

## Project Goal

Build a distributed order management platform using Spring Boot, Kafka, PostgreSQL, and an API Gateway.

Core business flow:

1. Create an order
2. Reserve inventory
3. Process payment
4. Create shipment
5. Notify stakeholders
6. Store audit history

---

## Epic 1: Platform Foundation

### Feature 1.1: Repository and service skeleton

#### Story 1.1.1 - Create mono-repo structure
As a developer, I want the repository structure for all services so that each microservice has a clear place in the codebase.

Acceptance Criteria:
- Service folders exist for `api-gateway`, `order-service`, `inventory-service`, `payment-service`, `shipping-service`, `notification-service`, and `audit-service`
- Infrastructure folders exist for Kafka, PostgreSQL, Prometheus, and Grafana
- Root build file is present

#### Story 1.1.2 - Create Spring Boot application starters
As a developer, I want Spring Boot application entry points for each service so that every service can be started independently.

Acceptance Criteria:
- Each service has a Spring Boot main class
- Each service can be launched as a standalone application

#### Story 1.1.3 - Define shared project conventions
As a developer, I want consistent package and naming conventions so that the codebase stays maintainable.

Acceptance Criteria:
- Standard package layout is agreed for controllers, services, repositories, domain, DTOs, and config
- Naming conventions for events, tables, and APIs are documented

### Feature 1.2: Local infrastructure

#### Story 1.2.1 - Set up PostgreSQL locally
As a developer, I want a local PostgreSQL environment so that services can persist data.

Acceptance Criteria:
- PostgreSQL container runs locally
- Database `myapp` is available
- Credentials are configured through environment variables

#### Story 1.2.2 - Set up Kafka locally
As a developer, I want a local Kafka broker so that services can exchange events asynchronously.

Acceptance Criteria:
- Kafka container runs locally
- Services can connect to Kafka at `localhost:9092`

#### Story 1.2.3 - Set up pgAdmin
As a developer, I want database administration access so that tables and data can be inspected easily.

Acceptance Criteria:
- pgAdmin container runs locally
- Database connection is configured

#### Story 1.2.4 - Create startup script
As a developer, I want a single startup script so that I can launch the project consistently.

Acceptance Criteria:
- `env.sh` exists for environment values
- `run.sh` sources `env.sh`
- `run.sh` can start one service or all services

---

## Epic 2: Order Management

### Feature 2.1: Create order API

#### Story 2.1.1 - Write HLD for order creation
As a product owner, I want a high-level design for order creation so that the solution boundaries and interactions are clear.

Acceptance Criteria:
- HLD defines API Gateway, Order Service, Kafka, and persistence flow
- HLD explains success and failure path

#### Story 2.1.2 - Write LLD for order creation
As a developer, I want a low-level design for order creation so that I know the exact classes, tables, and event model to implement.

Acceptance Criteria:
- LLD defines DTOs, entities, repositories, service layer, and outbox pattern
- LLD defines `OrderCreated` event payload

#### Story 2.1.3 - Implement order database schema
As a developer, I want database tables for orders so that order data can be persisted reliably.

Acceptance Criteria:
- Liquibase changelog creates `orders`, `order_items`, and `outbox_events`
- Tables are created in the intended schema
- Indexes exist on query fields

#### Story 2.1.4 - Implement create order API
As a user, I want to create an order so that I can place a purchase request.

Acceptance Criteria:
- `POST /api/v1/orders` exists
- Request validates customer, currency, and item data
- Response returns order id, status, total amount, and items

#### Story 2.1.5 - Publish order-created event
As a system, I want an event to be recorded after order creation so that downstream services can react asynchronously.

Acceptance Criteria:
- `OrderCreated` event is stored in outbox
- Event contains order metadata and items
- Outbox record is created in the same local transaction

#### Story 2.1.6 - Add order Swagger documentation
As a developer, I want API documentation so that the endpoint can be tested and consumed easily.

Acceptance Criteria:
- Swagger UI shows the create order endpoint
- Request and response schemas are documented

### Feature 2.2: Get order APIs

#### Story 2.2.1 - Implement get order by id API
As a user, I want to fetch an order by id so that I can view its details.

Acceptance Criteria:
- `GET /api/v1/orders/{orderId}` exists
- Returns order header and item list
- Returns a clear error when the order does not exist

#### Story 2.2.2 - Implement get all orders API
As a user, I want to see all orders so that I can browse order history.

Acceptance Criteria:
- `GET /api/v1/orders` exists
- Returns all persisted orders

#### Story 2.2.3 - Add order query indexing
As a developer, I want database indexes for common order queries so that reads stay fast.

Acceptance Criteria:
- Index exists for customer id
- Index exists for status
- Combined index exists for customer and status

### Feature 2.3: Order lifecycle updates

#### Story 2.3.1 - Add cancel order API
As a user, I want to cancel an order so that I can stop the fulfillment process when needed.

Acceptance Criteria:
- `POST /api/v1/orders/{orderId}/cancel` exists
- Order status updates correctly
- Cancellation rules are enforced

#### Story 2.3.2 - Add order status transitions
As a developer, I want explicit order status handling so that lifecycle changes are predictable.

Acceptance Criteria:
- Status transitions are defined
- Invalid transitions are rejected

---

## Epic 3: Inventory Management

### Feature 3.1: Inventory reservation from order event

#### Story 3.1.1 - Write HLD for inventory reservation
As a product owner, I want a high-level design for inventory reservation so that the reservation flow is understood before implementation.

Acceptance Criteria:
- HLD shows consumption of `OrderCreated`
- HLD defines reservation success and failure paths

#### Story 3.1.2 - Write LLD for inventory reservation
As a developer, I want a low-level design for inventory reservation so that I can implement the exact classes and tables.

Acceptance Criteria:
- LLD defines `Inventory`, `InventoryReservation`, and events
- LLD defines idempotency approach

#### Story 3.1.3 - Implement inventory schema
As a developer, I want inventory tables so that stock and reservations can be stored.

Acceptance Criteria:
- Liquibase creates inventory-related tables
- Relevant indexes are added

#### Story 3.1.4 - Consume `OrderCreated` event
As a system, I want inventory to react to new orders so that stock can be reserved automatically.

Acceptance Criteria:
- Inventory service consumes Kafka event
- Duplicate events do not create duplicate reservations

#### Story 3.1.5 - Publish inventory reservation event
As a system, I want reservation results to be published so that downstream services can continue the workflow.

Acceptance Criteria:
- `InventoryReserved` or `InventoryReservationFailed` is emitted

### Feature 3.2: Inventory release

#### Story 3.2.1 - Consume payment failure event
As a system, I want inventory to release stock on payment failure so that reserved stock is not held unnecessarily.

Acceptance Criteria:
- Inventory service consumes `PaymentFailed`
- Reserved quantities are released

#### Story 3.2.2 - Publish inventory released event
As a system, I want a release event to be published so that order state and audit can update.

Acceptance Criteria:
- `InventoryReleased` event is emitted after successful release

---

## Epic 4: Payment Processing

### Feature 4.1: Payment processing from order event

#### Story 4.1.1 - Write HLD for payment flow
As a product owner, I want a high-level design for payment processing so that the payment service behavior is clear.

Acceptance Criteria:
- HLD defines consumption of `OrderCreated`
- HLD defines success, failure, and compensation paths

#### Story 4.1.2 - Write LLD for payment flow
As a developer, I want a low-level design for payment processing so that implementation details are known.

Acceptance Criteria:
- LLD defines `Payment` entity, statuses, and events
- LLD defines mocked payment integration for initial version

#### Story 4.1.3 - Implement payment schema
As a developer, I want payment tables so that payment transactions can be stored.

Acceptance Criteria:
- Liquibase creates `payments` and required supporting tables
- Relevant indexes are added

#### Story 4.1.4 - Consume `OrderCreated` event
As a system, I want payment to react to order creation so that charges can be processed asynchronously.

Acceptance Criteria:
- Payment service consumes Kafka event
- Payment is marked pending then completed/failed

#### Story 4.1.5 - Publish payment result event
As a system, I want payment result events to be published so that shipping and inventory can continue.

Acceptance Criteria:
- `PaymentCompleted` or `PaymentFailed` event is emitted

### Feature 4.2: Refund and compensation

#### Story 4.2.1 - Add refund API
As a user, I want to refund a payment so that a paid order can be reversed when needed.

Acceptance Criteria:
- Refund API exists
- Refund status is tracked

#### Story 4.2.2 - Handle compensation scenarios
As a developer, I want compensation logic so that failures do not leave the system inconsistent.

Acceptance Criteria:
- Payment failure triggers inventory release
- Refund/cancel flow is documented

---

## Epic 5: Shipping and Fulfillment

### Feature 5.1: Shipment creation

#### Story 5.1.1 - Write HLD for shipping flow
As a product owner, I want a high-level design for shipment creation so that fulfillment boundaries are clear.

Acceptance Criteria:
- HLD shows `PaymentCompleted` as the trigger
- HLD defines success and failure conditions

#### Story 5.1.2 - Write LLD for shipping flow
As a developer, I want a low-level design for shipping so that I can build the shipment module accurately.

Acceptance Criteria:
- LLD defines `Shipment` entity and related events

#### Story 5.1.3 - Implement shipment schema
As a developer, I want shipment tables so that shipment records can be stored.

Acceptance Criteria:
- Liquibase creates shipment tables
- Relevant indexes are added

#### Story 5.1.4 - Consume `PaymentCompleted` event
As a system, I want shipping to create a shipment after successful payment so that fulfillment can start automatically.

Acceptance Criteria:
- Shipping service consumes Kafka event
- Shipment record is created

#### Story 5.1.5 - Publish shipment event
As a system, I want shipment events to be published so that notifications and audit can react.

Acceptance Criteria:
- `ShipmentCreated` event is emitted

### Feature 5.2: Delivery tracking

#### Story 5.2.1 - Add shipment tracking API
As a user, I want to track a shipment so that I can see fulfillment status.

Acceptance Criteria:
- Tracking API exists
- Shipment status can be retrieved by order id or shipment id

#### Story 5.2.2 - Add delivery status updates
As a developer, I want shipment status updates so that delivery lifecycle is tracked.

Acceptance Criteria:
- Delivered state is supported
- Status changes are persisted

---

## Epic 6: Notifications

### Feature 6.1: Event-driven notifications

#### Story 6.1.1 - Write HLD for notifications
As a product owner, I want a high-level design for notifications so that communication behavior is clear.

Acceptance Criteria:
- HLD defines event consumption for order, payment, inventory, and shipping events

#### Story 6.1.2 - Write LLD for notifications
As a developer, I want a low-level design for notifications so that I can implement channels and templates.

Acceptance Criteria:
- LLD defines notification entity, status, and channel handling

#### Story 6.1.3 - Implement notification schema
As a developer, I want notification tables so that notification history can be stored.

Acceptance Criteria:
- Liquibase creates notification tables

#### Story 6.1.4 - Consume business events
As a system, I want notifications to listen to business events so that customers and internal teams can be informed.

Acceptance Criteria:
- Notification service consumes relevant Kafka topics
- Mocked channel integration is available

#### Story 6.1.5 - Create notification history
As a user, I want notification history so that I can audit what was sent.

Acceptance Criteria:
- Notification history is persisted
- Notifications have status tracking

---

## Epic 7: Audit and Traceability

### Feature 7.1: Audit event storage

#### Story 7.1.1 - Write HLD for audit service
As a product owner, I want a high-level design for auditing so that we can trace important events across services.

Acceptance Criteria:
- HLD defines what events are captured
- HLD defines query and storage expectations

#### Story 7.1.2 - Write LLD for audit service
As a developer, I want a low-level design for audit logging so that I can store event payloads consistently.

Acceptance Criteria:
- LLD defines `AuditEvent` entity and repository

#### Story 7.1.3 - Implement audit schema
As a developer, I want audit tables so that event history can be stored durably.

Acceptance Criteria:
- Liquibase creates audit tables

#### Story 7.1.4 - Consume all business events
As a system, I want audit to consume all key events so that the system has a complete trail.

Acceptance Criteria:
- Audit service listens to order, inventory, payment, shipping, and notification events
- Events are stored with metadata and payload

### Feature 7.2: Audit query API

#### Story 7.2.1 - Add audit search API
As an operator, I want to query audit records so that I can troubleshoot and trace workflows.

Acceptance Criteria:
- Audit records can be queried by event type and date

---

## Epic 8: API Gateway and Security

### Feature 8.1: Gateway routing

#### Story 8.1.1 - Write HLD for API Gateway
As a product owner, I want a high-level design for the gateway so that all client traffic is routed through a single entry point.

Acceptance Criteria:
- HLD defines routing to backend services

#### Story 8.1.2 - Write LLD for API Gateway
As a developer, I want a low-level design for gateway routing so that I can configure routes and filters correctly.

Acceptance Criteria:
- LLD defines gateway routing and validation

#### Story 8.1.3 - Implement gateway routes
As a client, I want a single entry point so that I can call order APIs consistently.

Acceptance Criteria:
- Gateway routes to order endpoints
- Health endpoint works

### Feature 8.2: Security and validation

#### Story 8.2.1 - Add request validation
As a system, I want input validation so that malformed requests are rejected early.

Acceptance Criteria:
- Invalid payloads are rejected with useful messages

#### Story 8.2.2 - Add authentication and authorization
As a product owner, I want protected APIs so that only authorized users can access the platform.

Acceptance Criteria:
- API gateway performs auth checks
- Security configuration exists for downstream services

---

## Epic 9: Reliability and Observability

### Feature 9.1: Transactional outbox

#### Story 9.1.1 - Design transactional outbox
As a developer, I want an outbox design so that event publication is reliable.

Acceptance Criteria:
- Outbox pattern is documented
- Event publication is decoupled from business transaction

#### Story 9.1.2 - Implement outbox processor
As a developer, I want an outbox processor so that pending events are published to Kafka.

Acceptance Criteria:
- Processor reads pending events
- Processor updates status after publish

### Feature 9.2: Idempotency and retries

#### Story 9.2.1 - Design idempotency handling
As a developer, I want idempotency rules so that retries do not create duplicate side effects.

Acceptance Criteria:
- Event deduplication approach is documented

#### Story 9.2.2 - Implement retry and DLQ strategy
As an operator, I want retries and dead-letter handling so that failures are not lost.

Acceptance Criteria:
- Retry strategy is defined
- Poison messages are routed to DLQ

### Feature 9.3: Monitoring and tracing

#### Story 9.3.1 - Add health checks and metrics
As an operator, I want service health and metrics so that I can monitor the platform.

Acceptance Criteria:
- Actuator endpoints are enabled
- Metrics are exposed

#### Story 9.3.2 - Add distributed tracing
As an operator, I want traces so that I can follow the flow of an order across services.

Acceptance Criteria:
- Trace correlation is supported
- Jaeger/OpenTelemetry integration is planned or implemented

---

## Epic 10: CI/CD Pipeline and Deployment

### Feature 10.1: GitHub Actions setup

#### Story 10.1.1 - Design CI/CD pipeline architecture
As a DevOps engineer, I want a CI/CD pipeline architecture so that the deployment strategy is clear and scalable.

Acceptance Criteria:
- CI/CD flow is documented (build → test → deploy stages)
- Pipeline supports multiple environments (dev, staging, production)
- Pipeline is triggered on push to main/develop branches
- Rollback strategy is defined

#### Story 10.1.2 - Create GitHub Actions workflows directory
As a developer, I want a workflows directory structure so that CI/CD configurations are organized and maintainable.

Acceptance Criteria:
- `.github/workflows/` directory exists
- Separate workflow files for build, test, and deploy stages
- Workflow files are version controlled and documented

### Feature 10.2: Automated build and test

#### Story 10.2.1 - Implement unit test workflow
As a developer, I want automated unit tests so that code quality is verified on every commit.

Acceptance Criteria:
- GitHub Actions workflow runs on push and pull requests
- All services (7 microservices) run their unit tests
- Test reports are generated and published
- Workflow fails if tests fail

#### Story 10.2.2 - Implement code quality checks
As a developer, I want automated code quality scanning so that code standards are maintained.

Acceptance Criteria:
- Linting checks (CheckStyle/SpotBugs for Java) run for each service
- Code coverage reports are generated
- Quality gates are enforced
- Workflow fails if code quality thresholds are not met

#### Story 10.2.3 - Implement integration tests
As a developer, I want automated integration tests so that service interactions are validated.

Acceptance Criteria:
- Integration test workflow runs against local Docker containers
- PostgreSQL and Kafka containers are provisioned in CI
- End-to-end order flow is tested (create order → trigger downstream services)
- Test results are published

#### Story 10.2.4 - Add build step for all services
As a developer, I want automated builds so that artifacts are created and validated.

Acceptance Criteria:
- Maven/Gradle builds all services
- Artifacts (JARs) are cached for faster builds
- Build warnings are reported
- Workflow fails on build errors

### Feature 10.3: Docker and container registry

#### Story 10.3.1 - Create Dockerfiles for all services
As a DevOps engineer, I want Dockerfiles for each service so that containers can be built and deployed consistently.

Acceptance Criteria:
- Dockerfile exists for each of the 7 microservices
- Base images are optimized (Alpine/slim variants)
- Multi-stage builds are used to minimize image size
- Health checks are defined

#### Story 10.3.2 - Implement Docker image build and push
As a DevOps engineer, I want automated Docker image building so that container images are created and published.

Acceptance Criteria:
- GitHub Actions builds Docker images for each service on release
- Images are tagged with commit SHA and version number
- Images are pushed to a container registry (Docker Hub / GitHub Container Registry)
- Build secrets are managed securely

#### Story 10.3.3 - Implement Docker Compose for CI
As a developer, I want Docker Compose for CI/CD so that services can be tested together locally.

Acceptance Criteria:
- `docker-compose.ci.yml` exists with all services
- All dependencies (PostgreSQL, Kafka, Prometheus, Grafana) are included
- Images are pulled from the container registry
- Services start in correct order with health checks

### Feature 10.4: Deployment automation

#### Story 10.4.1 - Implement staging deployment workflow
As a DevOps engineer, I want automated staging deployment so that releases can be tested before production.

Acceptance Criteria:
- GitHub Actions workflow deploys to staging on release branch
- Environment variables are configured for staging
- Health checks verify deployment success
- Rollback script is available

#### Story 10.4.2 - Implement production deployment workflow
As a DevOps engineer, I want controlled production deployment so that releases are safe and traceable.

Acceptance Criteria:
- GitHub Actions workflow deploys to production on tag push
- Manual approval is required before production deployment
- Deployment is logged and audited
- Health checks verify deployment success

#### Story 10.4.3 - Add environment configuration management
As a DevOps engineer, I want centralized environment management so that configurations are consistent across environments.

Acceptance Criteria:
- Environment variables are managed in GitHub Secrets
- Different configs for dev, staging, and production
- Secrets are rotated and secured

### Feature 10.5: Monitoring and notifications

#### Story 10.5.1 - Add workflow status notifications
As a developer, I want notifications so that I am informed of build and deployment status.

Acceptance Criteria:
- Slack notifications on workflow success/failure
- Email notifications to maintainers on production deployment
- Notification includes commit author and details

#### Story 10.5.2 - Add deployment status dashboard
As an operator, I want a dashboard so that I can monitor deployment status across environments.

Acceptance Criteria:
- GitHub Actions workflow summary is visible
- Deployment status is tracked by environment
- Historical deployment logs are available for audit

### Feature 10.6: Security and compliance

#### Story 10.6.1 - Implement security scanning
As a DevOps engineer, I want security scanning so that vulnerabilities are detected early.

Acceptance Criteria:
- Dependency vulnerability scanning runs on all services
- SAST (Static Application Security Testing) is integrated
- Container image scanning detects vulnerabilities
- Workflow fails on high-severity vulnerabilities

#### Story 10.6.2 - Add branch protection and approval workflow
As a product owner, I want governance so that code changes are reviewed before merge.

Acceptance Criteria:
- Main branch requires pull request reviews
- CI workflow must pass before merge
- Deployment requires manual approval
- Audit trail is maintained

---

## Suggested MVP Release Slice

If you want to start small and ship value quickly, the first release slice should be:

1. Platform foundation
2. Order creation API
3. Order query APIs
4. Order-created event publication
5. Inventory reservation consumer
6. Payment consumer with mocked payment
7. Shipment creation consumer

This gives you a working event-driven order flow end to end.

---

## Suggested Delivery Order

1. Platform foundation
2. HLD for core order flow
3. LLD for core order flow
4. Order service APIs
5. Outbox and Kafka publishing
6. Inventory service
7. Payment service
8. Shipping service
9. Notifications
10. Audit
11. Security, observability, and hardening

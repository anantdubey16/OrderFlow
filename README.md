# OrderFlow

Multi-module Spring Boot scaffold for an event-driven order management platform.

## Modules

- `api-gateway`
- `order-service`
- `inventory-service`
- `payment-service`
- `shipping-service`
- `notification-service`
- `audit-service`

## First service

`order-service` is the first fully wired module and includes:

- REST API for creating and fetching orders
- JPA domain model
- transactional outbox entity
- service layer
- Kafka publisher stub

## Next step

Run `mvn test` or `mvn spring-boot:run -pl order-service -am` once dependencies are added and your local Java 21/Maven setup is ready.

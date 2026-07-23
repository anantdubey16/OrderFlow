#!/usr/bin/env bash

# OrderFlow environment
# Use localhost for local runs.
# Override these values in Docker Compose or container env when running inside Docker.

export DB_HOST=localhost
export DB_PORT=5432
export DB_NAME=myapp
export DB_USERNAME=admin
export DB_PASSWORD=admin123
export DB_SCHEMA=orderflow
export APP_TIMEZONE=Asia/Kolkata

export KAFKA_HOST=localhost
export KAFKA_PORT=9092
export KAFKA_BOOTSTRAP_SERVERS=localhost:9092

# Liquibase / JPA behavior
export LIQUIBASE_ENABLED=true
export LIQUIBASE_CHANGE_LOG=classpath:db/changelog/db.changelog-master.xml
export LIQUIBASE_DEFAULT_SCHEMA=orderflow
export LIQUIBASE_LIQUIBASE_SCHEMA=orderflow
export JPA_DDL_AUTO=validate

export API_GATEWAY_PORT=8080
export ORDER_SERVICE_PORT=8081
export INVENTORY_SERVICE_PORT=8082
export PAYMENT_SERVICE_PORT=8083
export SHIPPING_SERVICE_PORT=8084
export NOTIFICATION_SERVICE_PORT=8085
export AUDIT_SERVICE_PORT=8086

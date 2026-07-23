#!/usr/bin/env bash
set -euo pipefail

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"

if [[ -f "$ROOT_DIR/env.sh" ]]; then
  # shellcheck disable=SC1091
  source "$ROOT_DIR/env.sh"
elif [[ -f "$ROOT_DIR/.env" ]]; then
  # shellcheck disable=SC1091
  source "$ROOT_DIR/.env"
fi

export TZ="${APP_TIMEZONE:-UTC}"
export JAVA_TOOL_OPTIONS="${JAVA_TOOL_OPTIONS:-} -Duser.timezone=UTC"

if [[ -x "$ROOT_DIR/mvnw" ]]; then
  MVN_CMD="$ROOT_DIR/mvnw"
elif command -v mvn >/dev/null 2>&1; then
  MVN_CMD="mvn"
else
  echo "Maven is not available."
  echo "Install Maven or add a Maven wrapper (mvnw) to this repo, then run again."
  exit 1
fi

MODULE="${1:-order-service}"

case "$MODULE" in
  api-gateway|order-service|inventory-service|payment-service|shipping-service|notification-service|audit-service)
    ;;
  all)
    MODULE=""
    ;;
  *)
    echo "Usage: ./run.sh [all|api-gateway|order-service|inventory-service|payment-service|shipping-service|notification-service|audit-service]"
    exit 1
    ;;
esac

if [[ -z "$MODULE" ]]; then
  exec "$MVN_CMD" spring-boot:run -pl api-gateway,order-service,inventory-service,payment-service,shipping-service,notification-service,audit-service -am
else
  exec "$MVN_CMD" -f "$ROOT_DIR/$MODULE/pom.xml" spring-boot:run
fi

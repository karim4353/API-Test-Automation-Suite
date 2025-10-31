
# REST Assured Test Suite

## Overview
- REST Assured based Java tests for API functional & contract testing.
- JSON schema validation helpers and reusable assertions included.

## Build & Run
1. Install JDK 11+ and Maven.
2. From `rest-assured/` run:
   - `mvn test`
3. To run with custom base URL/token:
   - `API_BASE=http://localhost:3000 API_TOKEN=abc123 mvn test`

## Reports
- Surefire produces JUnit XML in `target/surefire-reports`.
- Allure integration is optional; generate allure results with appropriate plugin configuration.

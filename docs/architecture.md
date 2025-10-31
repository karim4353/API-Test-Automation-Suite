
# Architecture Overview

Components:
- Postman collections for API functional & contract tests.
- Newman for CLI execution and HTML/JUnit reporting.
- REST Assured (Java) for integration and contract tests with JSON Schema validation.
- CI (Jenkins/GitLab) orchestrates running collections, publishing results.
- Docker images provide reproducible runners for Newman and REST Assured.

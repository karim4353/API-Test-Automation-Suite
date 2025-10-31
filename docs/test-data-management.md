
# Test Data Management

- Use isolated test environments for destructive tests.
- Generate unique test data per run (timestamp or UUID).
- Keep sensitive data out of repository; use CI secrets/credentials store.
- Use teardown steps to clean created data.

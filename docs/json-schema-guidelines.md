
# JSON Schema Guidelines

- Use draft-07 compatible schemas.
- Keep schemas small and modular; reuse common definitions.
- Validate required fields and types; use `format` for emails, dates.
- Store schemas under `rest-assured/src/test/resources/schemas` and as collectionVariables in Postman for contract checks.

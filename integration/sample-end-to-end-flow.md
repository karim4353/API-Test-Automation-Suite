
# Sample End-to-End Flow

1. Use API to create test data (POST /users) and capture `id`.
2. Call UI automation with the created `id` as parameter to validate user appears in UI.
3. Clean up via API (DELETE /users/{id}).

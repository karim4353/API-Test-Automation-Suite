
# Postman Collections & Newman Runner

## Structure
- collections/: Postman collections (functional and contract tests)
- environments/: environment files for dev/qa
- scripts/: reusable snippets (pre-request, tests)
- run/: scripts to run collections with Newman

## Running locally (requires Node + newman)
1. Install newman: `npm i -g newman newman-reporter-html`
2. From repo root:
   `./postman/run/run_postman_collections.sh --env dev --collection api-functional-tests.postman_collection.json`
3. Reports will be generated in `postman/reports/` (created by the script).

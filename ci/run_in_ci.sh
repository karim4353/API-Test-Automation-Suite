#!/bin/bash
set -e
# Wrapper to run Newman and REST Assured in CI
./postman/run/run_postman_collections.sh --env ${ENV:-dev} --collection ${COLLECTION:-api-functional-tests.postman_collection.json}
pushd rest-assured
mvn test
popd

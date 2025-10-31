#!/bin/bash
# run_postman_collections.sh
# Usage: ./run_postman_collections.sh --env dev --collection api-functional-tests.postman_collection.json
ENV='dev'
COLLECTION='api-functional-tests.postman_collection.json'
while [[ $# -gt 0 ]]; do
  case $1 in
    --env) ENV="$2"; shift; shift; ;;
    --collection) COLLECTION="$2"; shift; shift; ;;
    *) shift; ;
  esac
done
BASE_DIR="$(cd "$(dirname "$0")" && pwd)/.."
ENV_FILE="${BASE_DIR}/postman/environments/${ENV}.postman_environment.json"
COL_FILE="${BASE_DIR}/postman/collections/${COLLECTION}"
echo "Running Newman with env=$ENV_FILE collection=$COL_FILE"
newman run "$COL_FILE" -e "$ENV_FILE" -r html,junit --reporter-html-export reports/newman-report.html --reporter-junit-export reports/newman-results.xml

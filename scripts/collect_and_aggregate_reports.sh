#!/bin/bash
# collect_and_aggregate_reports.sh
mkdir -p artifacts
cp postman/reports/*.html artifacts/ 2>/dev/null || true
cp postman/reports/*.xml artifacts/ 2>/dev/null || true
cp rest-assured/target/surefire-reports/*.xml artifacts/ 2>/dev/null || true
echo "Collected artifacts into artifacts/"

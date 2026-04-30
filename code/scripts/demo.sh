#!/usr/bin/env bash
#
# One-shot demo runner for the talk.
# Runs the standard test suite, then PIT (with the chosen profile),
# then opens the report.
#
# Usage:
#   ./scripts/demo.sh                # default: -Ppit (full mutation run)
#   ./scripts/demo.sh pit-walking    # any pit-* profile defined in pom.xml
#   ./scripts/demo.sh pit-robust
#   ./scripts/demo.sh pit-mockito
#   ./scripts/demo.sh pit-aislop

set -euo pipefail

cd "$(dirname "$0")/.."

PROFILE="${1:-pit}"

echo ">>> Running the standard test suite (the lie)"
mvn -q test

echo ""
echo ">>> Running PIT mutation analysis with profile '${PROFILE}' (the truth)"
mvn -q -P"${PROFILE}" verify

REPORT="target/pit-reports/index.html"
echo ""
if [ -f "$REPORT" ]; then
    echo ">>> Survivor map: $REPORT"
    if command -v xdg-open >/dev/null 2>&1; then
        xdg-open "$REPORT" >/dev/null 2>&1 &
    elif command -v open >/dev/null 2>&1; then
        open "$REPORT" >/dev/null 2>&1 &
    fi
else
    echo "!!! Report not found at $REPORT" >&2
    exit 1
fi

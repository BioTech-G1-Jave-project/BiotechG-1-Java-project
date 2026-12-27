#!/usr/bin/env sh
set -eu
cd "$(dirname "$0")"
mkdir -p build
javac -d build backend/*.java
exec java -cp build LabWeb "${1:-8080}" "${2:-data/lab-state.dat}"

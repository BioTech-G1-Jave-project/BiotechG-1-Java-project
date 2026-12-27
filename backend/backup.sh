#!/usr/bin/env sh
set -eu
cd "$(dirname "$0")"
mkdir -p build
javac -d build backend/*.java
exec java -cp build BackupState data/lab-state.dat backups

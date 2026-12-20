#!/usr/bin/env sh
set -eu
docker run --rm -p 8080:8080 bank-statement-service:1.0

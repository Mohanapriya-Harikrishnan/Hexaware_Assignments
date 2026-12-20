#!/usr/bin/env sh
set -eu
docker build --pull -t bank-statement-service:1.0 .
docker image ls bank-statement-service:1.0
docker image inspect bank-statement-service:1.0 --format='{{.Size}} bytes'

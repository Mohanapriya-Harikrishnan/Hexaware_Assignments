# 5. Runtime secrets and 4. container build

## Supplying secrets safely
Never use `ENV DB_PASSWORD=...`, `ARG DB_PASSWORD=...`, `COPY .env`, or hard-code credentials in Java source. Docker build arguments and environment variables written into image layers can leak through image inspection/history.

Recommended runtime pattern:
1. Store the database username/password or connection secret in AWS Secrets Manager / Azure Key Vault.
2. Give the container workload a narrowly scoped IAM task role / Azure managed identity.
3. At startup, the workload identity retrieves the secret from the secret store (or the platform injects it as a mounted secret/secret reference).
4. Supply only required values to the running container, e.g. `DB_HOST`, `DB_NAME`, `DB_USER`, `DB_PASSWORD`, and a trusted CA certificate path. Do not print secret values.
5. Rotate credentials and grant access only to the statement-service workload. Prefer short-lived tokens/identity-based authentication where supported.
6. Enforce TLS and validate the database certificate; do not disable hostname/CA verification.

### Example local-only runtime injection
Use a protected local environment file that is excluded by `.dockerignore` and source control. Do not commit it.

```bash
docker run --rm -p 8080:8080 --env-file .env bank-statement-service:1.0
```

This demonstrates runtime injection only. For production, use the cloud platform's secret reference/identity integration rather than distributing a long-lived `.env` file.

## Dockerfile design
- Multi-stage build: Maven/JDK exists only in the build stage.
- Runtime stage contains JRE only.
- Runs as a non-root `app` user.
- No credentials are copied into either stage.
- Uses a fixed application artifact name and exposes port 8080.

## Build commands and output capture
Run:

```bash
docker build --pull -t bank-statement-service:1.0 .
docker image ls bank-statement-service:1.0
docker image inspect bank-statement-service:1.0 --format='{{.Size}} bytes'
```

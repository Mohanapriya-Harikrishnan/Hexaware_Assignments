# 3. Shared-responsibility model

Cloud security is shared. The provider secures the underlying cloud infrastructure and operates the managed database platform; the bank remains accountable for its data, identities, application, configuration and regulatory obligations. The exact split varies by service (IaaS vs managed PaaS).

## Cloud provider responsibilities
- Physical data-centre security, facilities, hardware and core networking.
- Hypervisor/host infrastructure and foundational cloud services.
- Managed database service infrastructure, database host OS and service maintenance within the provider's managed boundary.
- Availability and durability mechanisms that the selected managed service contract/configuration provides.

## Bank responsibilities (must remain owned by the bank)
1. **Data governance:** classify customer statements, define retention/deletion, data residency, privacy and regulatory compliance.
2. **Identity and access:** IAM/RBAC, MFA, privileged access reviews, workload identities, least-privilege roles, credential rotation and offboarding.
3. **Network configuration:** VPC/VNet/subnets, route tables, WAF rules, security groups/NSGs, private endpoints, egress controls and admin VPN/bastion.
4. **Application security:** secure Java code, authentication/authorization, customer-level access checks, session handling, input validation, dependency patching, API rate limiting and secure error handling.
5. **Container and supply chain:** trusted base images, image scanning/signing, patching, non-root execution, SBOM, registry access and deployment approvals.
6. **Secrets and keys:** secret-store policies, key ownership/rotation, access logging, recovery and separation of duties.
7. **Database configuration/data:** schema, DB users/roles, grants, TLS enforcement, encryption settings, backups/PITR configuration, restore tests, audit settings and query security.
8. **Monitoring and response:** logs, alert thresholds, audit retention, incident response, breach notification, forensic readiness and disaster-recovery exercises.
9. **Resilience:** capacity planning, multi-zone architecture, RTO/RPO decisions, failover tests and business continuity.
10. **People/process:** security training, change management, vendor risk, penetration tests and periodic control evidence.

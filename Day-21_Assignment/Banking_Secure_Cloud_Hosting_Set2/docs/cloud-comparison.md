# 2. Managed MySQL comparison: AWS vs Azure

**Target engine:** MySQL 8.4 LTS. Confirm that the required engine minor version and service features are available in the selected region before provisioning.

| Area | AWS – Amazon RDS for MySQL | Azure – Database for MySQL Flexible Server |
|---|---|---|
| MySQL 8.4 | RDS documentation includes MySQL 8.4 support. | Flexible Server lists MySQL 8.4 as a supported major version. |
| Private networking | Place RDS in a private DB subnet group in a VPC; security groups restrict inbound access. | VNet integration/private access gives the server a private IP; public access can be disabled. |
| Encryption | RDS storage encryption integrates with AWS KMS; TLS 1.2/1.3 supported for MySQL 8.4. | AES-256 at-rest encryption; system-managed or customer-managed keys in Key Vault; TLS in transit. |
| Operations | Managed backups, patching, monitoring, Multi-AZ options (configuration dependent). | Managed patching/maintenance, backups/PITR, HA options and monitoring. |

## AWS – two advantages
1. **Mature AWS integration:** VPC, security groups, IAM, KMS, Secrets Manager, CloudWatch and ECS/Fargate work together for a private Java service.
2. **Encryption and TLS controls:** RDS supports KMS-backed storage encryption and TLS 1.2/1.3 for MySQL 8.4; network access can be limited with security groups.

## AWS – two limitations
1. **Managed-service restrictions:** no host-level shell access and some MySQL features/privileges are unsupported or restricted; confirm compatibility for extensions and administration tasks.
2. **Encryption is a creation-time decision:** an existing unencrypted RDS DB instance cannot simply be modified in place to become encrypted; migration/restore is required. For MySQL 8.4, explicitly enable `require_secure_transport` because its documented default is OFF.

## Azure – two advantages
1. **Private VNet deployment:** Flexible Server supports private access using VNet integration, allowing the service to be reached through private IP addresses.
2. **Built-in protection:** encryption at rest (including backups) and TLS in transit; Key Vault customer-managed keys are available, alongside managed backups and HA options.

## Azure – two limitations
1. **Network mode is a provisioning choice:** the connectivity method cannot be changed after server creation; choose private VNet access correctly at deployment time.
2. **Managed engine constraints:** not every MySQL feature, privilege, storage engine or parameter is exposed; major-version upgrades require a migration/dump-and-restore path rather than an automatic in-place major upgrade.

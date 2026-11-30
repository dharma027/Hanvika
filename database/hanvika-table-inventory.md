# Local `hanvika` table inventory

Inspected the locally configured MySQL schema on 2026-11-30. `information_schema.tables` reported these 22 physical tables. The row counts below are approximate estimates supplied by MySQL.

| Table | Estimated rows | Use found in project |
|---|---:|---|
| `AGGREGATION_REQUEST_RESPONSE_LOG` | 0 | Aggregation request/response entity |
| `CENTRAL_DB_COMPANY_DETAILS` | 3 | Company and plant master entity and queries |
| `CENTRAL_DB_PRIMARY_PRODUCTION_DATA` | 89 | Primary production entity and reporting queries |
| `CENTRAL_DB_PRIMARY_SECONDARY_MAPPING_PRODUCTION_DATA` | 0 | Primary/secondary mapping entity |
| `CENTRAL_DB_PRIMARY_UNIQUE_CODE_LOTS` | 17 | Primary code lot entity and queries |
| `CENTRAL_DB_PRIMARY_UNIQUE_CODE_MASTER` | 99,274 | Primary generated code entity and queries |
| `CENTRAL_DB_PRODUCT_MASTER` | 5 | Central product master entity and queries |
| `CENTRAL_DB_PRODUCTION_DATA` | 0 | Referenced directly by SQL in the project |
| `CENTRAL_DB_SECONDARY_PRODUCTION_DATA` | 0 | Secondary production entity and queries |
| `CENTRAL_DB_SECONDARY_UNIQUE_CODE_LOTS` | 3 | Secondary code lot entity and queries |
| `CENTRAL_DB_SECONDARY_UNIQUE_CODE_MASTER` | 99,234 | Secondary generated code entity and queries |
| `CENTRAL_DB_STATE_MASTER` | 0 | State master entity |
| `CENTRAL_DB_UNIQUE_CODE_MASTER` | 0 | Referenced directly by SQL in the project |
| `CENTRAL_DB_URL_ACCESS_USER` | 31 | URL access user entity and queries |
| `HIBERNATE_SEQUENCE` | 1 | Hibernate identifier sequence |
| `PRIMARY_SECONDARY_AGGREGATION_DATA` | 0 | Aggregation entity |
| `PRODUCT_MASTER` | 4 | Product master entity and queries |
| `RANDOM_NUMBER_MASTER` | 2,479,809 | Generated random number entity and code generation queries |
| `REQUEST_RESPONSE_LOG` | 2,057 | Request/response logging entity |
| `STATIC_PRODUCT_MASTER` | 0 | Static product entity |
| `USER_MASTER` | 5 | User entity and authentication queries |
| `USER_TYPE_MASTER` | 6 | User type entity and authentication queries |

No table was dropped. Several tables currently have zero rows but are still mapped or queried. Removing them would break features when those workflows next write or read data. The count is an estimate and can change as the application runs.

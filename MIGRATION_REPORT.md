# Migration inventory and report

## Source inventory

The supplied source contained 159 Java classes, 31 JSP/JSPX pages, Spring MVC and Hibernate XML configuration, static JavaScript/CSS/images, CKFinder assets, 181 legacy JARs, SQL scripts, product images, and leaflet PDFs. This copy has 161 Java classes after adding the Boot entry point and servlet configuration. The artificial `javax-crypto.jar` was removed; the other legacy JARs and the existing uncommitted source edits/untracked assets were preserved. The original project was not changed.

Source areas found include login/session handling, user and product management, plant/line configuration, primary and secondary unique-code generation, QR scan/print data, aggregation, Excel upload/export, dashboards/reports, request/response logging, and central/local synchronization.

## Changes made

- Added a Java 17 Maven build using Spring Boot 2.7.18 and an executable WAR with embedded Tomcat.
- Added the `com.hanvika` application entry point and migrated Java and XML references from `com.SynergyCodesGen` to `com.hanvika`.
- Kept the existing Spring XML bean graph and Hibernate mappings; updated the Spring ORM integration from Hibernate 4 to Hibernate 5.
- Set the HTTP port to 8085, configured JSP resolution, and registered the legacy encoding, CORS, Hibernate session, gzip, and CKFinder servlet mappings for embedded Tomcat.
- Set Hibernate schema handling to `validate`, so startup will not create or update tables.
- Externalized datasource, mail, SFTP, and app configuration. Credentials and the CKFinder license key from the supplied configuration were removed from the copy; example configuration files contain empty credential fields.
- Changed primary and secondary generation logging from one record per code to one progress record per 10,000 successful inserts.
- Added Maven build, startup, README, and migration/performance reports.

## Build and test results

- Java runtime used: Temurin 17.0.19.
- `mvn -DskipTests package`: succeeded after resolving legacy source dependencies.
- `mvn -o test`: succeeded. No automated test cases are present, so Maven ran no application tests.
- The executable WAR starts Spring Boot and embedded Tomcat initialization, then exits because the test environment has no configured/running local MySQL database. Login-page and database-backed behavior were not verified.
- `mvn clean` was blocked once by a locked generated JAR under `target`; subsequent `mvn package` and `mvn test package` runs succeeded without cleaning.

## Database compatibility decision

The supplied configuration is inconsistent: `build.properties` points at SQL Server, while `src/main/res/envSettings.properties` combines the MySQL JDBC driver/dialect with a SQL Server JDBC URL. Source queries include SQL Server-specific expressions such as `ISNULL`, `GETDATE`, and SQL Server query syntax. The source also maintains a separate SSPL SQL Server connection for generated random numbers. The master script contains MySQL-style DDL. The migrated local datasource now defaults to the requested MySQL 8 database, while the separate SSPL settings remain external configuration. The SQL Server-specific local queries still need MySQL rewrites and database-backed verification before those flows can be called MySQL compatible.

The master SQL script now names `HanvikaServerApplication`, has its broad `GRANT ALL` statement removed, and uses `CHANGE_ME` for seed-user passwords and company access keys. Review it against a backup and the real schema before applying it. Hibernate uses `validate` and does not modify the schema.

## Remaining acceptance checks

- Start against the intended MySQL 8 schema and verify startup/hibernate mappings; first rewrite the remaining SQL Server-specific local queries.
- Exercise login/logout, dashboard, product forms, primary/secondary generation, QR print/scan, imports/exports, reports, and synchronization.
- Confirm the external app configuration and remote integration endpoint/authentication values.
- Validate the local MySQL schema/query migration and the separate SQL Server integration together.
- Benchmark 100,000 generated codes with the target database and hardware before making throughput claims.

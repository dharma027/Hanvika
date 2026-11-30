# Hanvika Server Application

This is the Java 17 / Spring Boot 2.7.18 migration of the supplied Spring MVC application. It keeps the JSP pages and legacy MVC configuration, packages as an executable WAR, and listens on port 8085.

## Requirements

- 64-bit Java 17
- Maven 3.8 or newer
- MySQL 8 for the local datasource

The migrated configuration defaults to the requested MySQL 8 database, `HanvikaServerApplication`. The original source has database-specific queries and an additional SSPL SQL Server integration; see [MIGRATION_REPORT.md](MIGRATION_REPORT.md) before using MySQL with those workflows.

## Configure

From this folder, create the two local configuration files:

```powershell
Copy-Item envSettings.properties.example envSettings.properties
Copy-Item appConfig.properties.example appConfig.properties
```

Edit `envSettings.properties` and set `datasource.url`, `datasource.username`, and `datasource.password` for your MySQL instance. The defaults point to `localhost:3306/HanvikaServerApplication`. Update the external mail, SFTP, and SSPL UAT settings only if those integrations are in use. Do not commit these local files.

Edit `appConfig.properties` for any API credentials, static integration URLs, report recipients, and file locations needed in your environment. Secret values were cleared from the supplied source configuration. The app uses this external file at startup.

The SQL file [SYNERGY_CODES_GEN_MASTER_SCRIPTS.sql](SYNERGY_CODES_GEN_MASTER_SCRIPTS.sql) is the supplied database script with the database name updated and user seed passwords and company keys replaced with `CHANGE_ME`. Review its tables and statements against your existing database before applying it. It does not drop tables.

## Build and run

```powershell
mvn clean package
java -jar target\HanvikaServerApplication.war
```

Or run `start-hanvika.bat`. The app URL is [http://localhost:8085](http://localhost:8085). Logs are written to `hanvikaServerApplication.log` unless `HANVIKA_LOG_FILE` is set.

The generated WAR can also be deployed to a compatible external Tomcat 9 server. Keep the two local properties files beside the WAR or set the corresponding environment and `HANVIKA_APP_CONFIG` values.

## Notes

- Hibernate schema handling is set to `validate`; it will not automatically create or alter tables.
- The old Spring context, Hibernate mappings, authentication behavior, endpoints, JSPs, assets, and existing integrations are retained. The migration report calls out the parts that still need a database-backed acceptance test.
- Maven test currently reports success but the project contains no automated test cases. Login, database-backed workflows, central sync, QR generation, and the 100,000-code benchmark were not verified in this environment.

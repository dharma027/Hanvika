# Hanvika Server Application

Java 17, Maven, Spring Boot 2.7.18 web application. Existing JSP pages and MySQL schema are retained. Maven packages an executable WAR because the application uses JSPs.

## Requirements

- JDK 17 (select the JDK, not a JRE, in STS)
- Maven 3.8+
- MySQL 8 with the `hanvika` schema available on `localhost:3307`

Database and mail settings are read from `envSettings.properties`; application integration settings are read from `appConfig.properties` in the project folder. Create the local files from the examples, then enter your local MySQL password and the mail/SFTP/API values you actually use. The tracked examples contain no working credentials. Keep the local property files out of Git.

```powershell
Copy-Item envSettings.properties.example envSettings.properties
Copy-Item appConfig.properties.example appConfig.properties
```

## Run in Spring Tools Suite

1. Import the project using **File → Import → Maven → Existing Maven Projects** and choose this folder.
2. Set the project JRE and Maven JRE to JDK 17.
3. Right-click the project and choose **Maven → Update Project**.
4. Right-click `HanvikaServerApplication.java` and choose **Run As → Spring Boot App**.
5. Open [http://localhost:8085/login](http://localhost:8085/login).

Stop the Spring Boot launch before running Maven `clean`. On Windows, a running app can keep `target/HanvikaServerApplication.war` open; Maven then cannot delete that file and `clean` fails. After stopping the launch, run `mvn clean package -DskipTests`.

## Run from a terminal

Use JDK 17 for both Maven and Java:

```powershell
mvn clean package -DskipTests
java -jar target\HanvikaServerApplication.war
```

The default HTTP port is 8085. Set `SERVER_PORT` to override it.

## Database

Hibernate schema changes are disabled (`ddl-auto=none`). The current local `hanvika` database has 22 physical tables. The entity mappings and SQL statements reference them, so no extra table was safe to drop during cleanup. See [database/hanvika-table-inventory.md](database/hanvika-table-inventory.md).

## Build notes

The project retains several local JAR dependencies in `lib/`; Maven warns that their `systemPath` entries are project-local. These are warnings, not the cause of the reported `clean` failure, and the jars are included with the WAR. The clean failure in the supplied log was because the running application held the WAR open.

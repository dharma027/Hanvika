# Unique-code generation performance findings

## Current path

The active primary and secondary generation methods are in `com.hanvika.services.CentralDBService`. The source times the overall operation but does not separate CPU, random generation, database, file, or network time.

The per-code path performs a unique-number generation that checks and inserts into `RANDOM_NUMBER_MASTER` through a separate SSPL SQL Server connection, checks the UID against the Hibernate database, and saves the code entity. This creates multiple database operations per code and opens/closes the SSPL connection for each random number. The active loops also logged every generated code; that was changed to progress logging every 10,000 successful inserts.

## Measurement

No 100,000-code benchmark was run. The required SQL Server and SSPL database, target data, and credentials were not available. No generation time, batch throughput, memory use, or 100,000-per-minute result is claimed.

## Next optimization work

The separate random-number insert/check and per-UID existence query are the leading database round-trip candidates. They cannot safely be removed based on source inspection alone: uniqueness depends on database constraints and an integration table in the separate SSPL database. Validate transaction/constraint behavior first, then measure connection reuse and a prepared-statement batch strategy against that database. QR image creation, file output, printing, network synchronization, and dashboard polling should be timed separately when running the actual workflows.

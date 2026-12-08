# RideSync - Simplified Beginner Java Version

Console-based ride booking and driver matching project using Java 21, MySQL, JDBC, JUnit 5 and Mockito.

## Features
- Request a ride and match the nearest available driver
- Confirm, start, complete, cancel and reassign trips
- Standard and surge fare calculation
- Driver location simulation and stale-driver handling
- Zone-wise driver counts and concurrent notifications
- Console dashboard and automated tests

## Project folders
- `src/main/java/com/ridesync/entity` - Rider, Driver, Vehicle, Trip, LocationPing, Rating and fare strategies
- `src/main/java/com/ridesync/dao` - Service interface and SQL implementation
- `src/main/java/com/ridesync/exception` - Custom exceptions
- `src/main/java/com/ridesync/util` - Database connection and configuration
- `src/main/java/com/ridesync/main` - Console menu and ride pipeline
- `src/test` - JUnit and Mockito tests
- `sql` - Database schema and sample data

## Setup
1. Install Java 21+ and MySQL 8.
2. Run `sql/01_schema.sql`, then `sql/02_seed_data.sql` in MySQL.
3. Set your local database username and password in `db.properties`.
4. Place the required JDBC/JUnit/Mockito JAR dependencies in `lib/`.
5. Run `.\build.ps1`, then `.\test.ps1` or `.\run.ps1` in Windows PowerShell.

Do not commit real database passwords. The `lib` folder is intentionally not included; download dependencies from their official sources or add your own local JARs.

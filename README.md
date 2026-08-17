# FunFit-Zumba-Management-Phase-End-Project

Based on the supplied A-Z of Backend and Database Development assignment.

## Technologies
Java 21 LTS, Servlets, JSP, Maven 3.9.15, JDBC, MySQL, Apache Tomcat 10.1+

## Features
- Participant CRUD operations
- Batch CRUD operations
- Batch assignment management
- Query participants by batch

## Setup
1. Run `database/schema.sql` to initialize the database schema
2. Edit database credentials in `src/main/java/com/zumba/util/DBConnection.java`
3. Run `mvn clean package` to build the WAR file
4. Deploy `target/zumba-management.war` to Apache Tomcat 10.1+

## Java Runtime
**Upgraded to Java 21 LTS** - Long-term support until September 2031 with enhanced performance and security features.

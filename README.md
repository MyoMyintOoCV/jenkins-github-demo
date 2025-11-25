# Jenkins GitHub Demo Project

A Java Maven project demonstrating Jenkins CI/CD pipeline with GitHub integration.

## Project Structure
- `src/main/java` - Source code
- `src/test/java` - Unit tests
- `Jenkinsfile` - Jenkins pipeline configuration
- `pom.xml` - Maven configuration

## Features
- Calculator with basic arithmetic operations
- String utility functions
- Comprehensive unit tests with JUnit 5
- Code coverage with JaCoCo
- Jenkins pipeline with multiple stages

## Prerequisites
- Java 11+
- Maven 3.6+
- Jenkins 2.300+
- GitHub account

## Local Testing
```bash
mvn clean compile
mvn test
mvn jacoco:report
1. Project Overview

This project demonstrates a scalable and reusable API automation framework built using Java, REST Assured, and TestNG.

The framework is designed to automate REST API testing for an e-commerce application, covering product listing, filtering, sorting, pagination, and CRUD operations.

It follows a modular architecture using reusable API clients, endpoint-specific service classes, externalized test data, and common utility methods.

2. Technology Stack

Programming Language: Java

API Automation: REST Assured

Test Framework: TestNG

Build Tool: Maven

Test Data Management: JSON

Logging: Log4j / SLF4J

Reporting: Allure / TestNG Reports

Version Control: Git / GitHub

CI/CD: Jenkins / GitLab CI

3. Project Structure

RestAssuredFramework/
│
├── src/
│   ├── main/
│   │   └── java/
│   │       ├── client/
│   │       │   └── ApiClient.java
│   │       │
│   │       ├── services/
│   │       │   └── UserService.java
│   │       │
│   │       └── utils/
│   │           └── ApiUtils.java
│   │
│   └── test/
│       ├── java/
│       │   └── tests/
│       │       ├── testdata
│       │       └── UserApiTest.java
│       │
│       └── resources/
│           ├── testdata.properties
│           └── testng.xml
│
├── pom.xml
└── README.md

4. Framework Architecture

The framework follows a layered architecture:

Test Layer

Contains TestNG test classes.

Handles test execution and assertions.

Validates API response codes, response payloads, headers, and business rules.

Service Layer

Contains endpoint-specific service classes.

Manages API endpoints, query parameters, and request payloads.

Provides reusable methods for product-related API operations.

API Client Layer

Provides common HTTP methods: GET, POST, PUT, PATCH, and DELETE.

Handles request specifications, headers, authentication, and response handling.

Utility Layer

Manages configuration, test data, JSON parsing, and reusable helper methods.


8. How to Execute Tests

Prerequisites

Java JDK 17 or above

Maven 3.8 or above

Git

IDE such as IntelliJ IDEA or Eclipse

Clone the Repository

git clone <repository-url>
cd RestAssuredFramework

Install Dependencies

mvn clean install

Execute All Tests

mvn clean test

Execute Specific Test Class

mvn test -Dtest=ProductListingApiTest

Execute TestNG Suite

mvn test -DsuiteXmlFile=src/test/resources/testng.xml

9. Reporting and Logging

TestNG reports provide test execution results.

Allure reporting can be integrated for detailed execution reports.

Logging captures request details, response details, execution status, and failures.

Failed test cases can be analyzed using request/response logs.

10. CI/CD Integration

The framework can be integrated with Jenkins or GitLab CI pipelines to support automated API regression testing.

Typical pipeline stages:

Checkout source code from Git.

Configure Java and Maven.

Install dependencies.

Execute REST API automation tests.

Generate test execution reports.

Publish reports and notify stakeholders.

11. Key Framework Features

Reusable REST Assured API client.

Modular service and test layers.

Data-driven API testing.

Externalized configuration and test data.

Reusable GET, POST, PUT, PATCH, and DELETE methods.

Request and response validation.

Authentication and header management.

TestNG-based parallel execution support.

CI/CD integration readiness.

Scalable architecture for adding new API endpoints.

12. Future Enhancements

OAuth 2.0 and JWT authentication support.

JSON schema validation.

Database validation using JDBC.

API performance and response-time validation.

Docker-based test execution.

Enhanced Allure reporting.

Integration with cloud-based test environments.

Author: QA Automation Engineering

Framework: REST Assured + Java + TestNG

Purpose: Reusable, scalable, and maintainable REST API automation.

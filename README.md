# DemoQA Selenium Automation

## Project Overview

This project demonstrates automated functional UI testing of the DemoQA web application using Selenium WebDriver, Java, TestNG, Page Factory, and Excel-based data-driven testing.

It was developed as part of the IT Bootcamp QA Software Testing course.

## Technologies Used

- Java 21
- Selenium WebDriver 4.52.0
- TestNG 7.12.0
- WebDriverManager 6.4.0
- Apache POI 6.0.0
- Maven
- IntelliJ IDEA
- Git and GitHub

## Test Scenarios

| Test | Validation |
| --- | --- |
| Successful Login | Correct username and Logout button visibility. |
| Successful Logout | Login button visibility and correct URL redirection. |
| Add Single Record | Successful creation of a record using Excel test data. |
| Add Multiple Records | Creation and validation of multiple records using Excel test data. |

## Web Tables Validation

Each newly added record is validated against the following fields:

- First Name
- Last Name
- Email
- Age
- Salary
- Department

## Project Structure

```text
src/test/java/
├── Base/
│   ├── BaseTest.java
│   └── ExcelReader.java
├── Pages/
│   ├── HomePage.java
│   ├── LoginPage.java
│   ├── ProfilePage.java
│   ├── SidebarPage.java
│   └── WebTablesPage.java
└── Tests/
    ├── LoginTest.java
    ├── LogoutTest.java
    └── WebTables.java

TestData.xlsx
pom.xml
testng.xml
```

## Key Features

- Page Object Model with Page Factory
- Data-driven testing using Excel and Apache POI
- Reusable page classes and helper methods
- Dynamic test data processing
- Web table manipulation and validation
- TestNG assertions and annotations
- Automated browser setup and cleanup
- Implicit waits

## Application Under Test

https://demoqa.com/

## Running the Tests

1. Clone or download the repository.
2. Open the project in IntelliJ IDEA.
3. Configure JDK 21 or later.
4. Load Maven dependencies.
5. Configure the test data in TestData.xlsx.
6. Run the test classes using TestNG.

## Author

Jelena Milovanovic – QA Software Testing

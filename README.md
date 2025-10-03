# Selenium-Cucumber Test Automation Project

## Overview
This project is a **test automation framework** built using **Selenium WebDriver** and **Cucumber** for behavior-driven development (BDD).  
It is designed to automate web application testing, execute feature files, and generate detailed test reports.

## Technologies Used
- **Language:** Java  
- **Automation:** Selenium WebDriver  
- **BDD Framework:** Cucumber  
- **Build Tool:** Maven  
- **Test Runner:** TestNG / JUnit (depending on setup)  
- **Reporting:** Cucumber HTML Reports, Extent Reports  
- **Version Control:** Git  

## Features
- Automates functional test scenarios for web applications  
- Supports BDD with Gherkin feature files  
- Page Object Model (POM) implementation for maintainable code  
- Generates detailed test execution reports  
- Supports cross-browser testing (Chrome, Firefox, etc.)  

## Project Structure
src
├─ main
│ └─ java
│ └─ pageObjects
└─ test
├─ java
│ └─ stepDefinitions
└─ resources
└─ features
pom.xml

## Installation & Setup
1. **Clone the repository:**  
   ```bash
   git clone <your-repo-url>
2.Install Java (JDK 8 or above) and Maven.

3.Navigate to the project directory and install dependencies:
mvn clean install
4.Run tests using Maven:
mvn test
5.Open reports (if configured):
Cucumber HTML Report: target/cucumber-reports/
Extent Report: target/extent-reports/
---------------Usage------------------------
1.Write new scenarios in .feature files under src/test/resources/features.
2.Implement corresponding step definitions in src/test/java/stepDefinitions.
3.Run your tests via Maven or your IDE.

------------------Contributing------------------

1.Fork the repository.
2.Create a branch: git checkout -b feature/YourFeature
3.Commit your changes: git commit -m "Add some feature"
4.Push to the branch: git push origin feature/YourFeature
5.Create a pull request.

-------------------License-----------------------

This project is open source and available under the MIT License

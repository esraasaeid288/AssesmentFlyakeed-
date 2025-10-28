# DemoBlaze Automation Framework

## Overview
This project is a Selenium-based automated testing framework for the DemoBlaze e-commerce website.  
It is designed with maintainability and scalability in mind, following industry-standard best practices.

## Technology 
| Component        | Technology Used |
|------------------|------------------|
| Programming Language | Java |
| Test Framework   | TestNG |
| Build Tool       | Maven |
| Design Pattern   | Page Object Model (POM) |
| Browser Management | WebDriverManager |
| Logging          | Log4j2 (via SLF4J binding) |
| Test Data Source | JSON Files |
| Failure Evidence | Automatic Screenshot Capture |
| Reporting        | Allure |

---

## Test Coverage
✔ Valid Login  

✔ Invalid Login  

✔ Add product to cart  

✔ Remove product from cart

✔PlaceOrder with Missing
Creditcard

✔ Place order with confirmation validation

---
## How to Run Tests

###  Prerequisites
- Java 17+
- Maven 3.9+
- (Optional, for advanced reporting) **Allure CLI**
    - macOS: `brew install allure`
    - Windows (PowerShell): `winget install -e --id QametaSoftware.Allure`

---

### Sequential Execution Options

### First Option: from terminal

mvn clean test -DsuiteXmlFile=testng.xml
### Second option: From IntelliJ IDEA
Right-click testng.xml → Run 'testng.xml'
### Third option — Default Maven run 
mvn clean test

###  Parallel ExecutionExecution Options
### First Option: from terminal
mvn clean test -DsuiteXmlFile=testng-parallel.xml
### Second option: From IntelliJ IDEA
Right-click testng-parallel.xml → Run 'testng-parallel.xml'

### To open Allure Report 
allure serve target/allure-results

ParaBank Automation Project
===========================

Overview
--------
This project automates the testing of the ParaBank demo banking website using Selenium WebDriver, TestNG, Maven, and Extent Reports. 
It follows the Page Object Model (POM) design pattern for maintainability and supports parallel execution on multiple browsers.

Requirements
----------
- Java 11+
- Selenium WebDriver
- TestNG (test framework & reporting)
- Maven (build & dependency management)
- Log4j (logging)
- Apache POI (Excel data-driven testing)
- Extent Reports (detailed HTML reports with screenshots)
- WebDriverManager (automatic driver binaries management)

Project Structure
-----------------
ParaBank-Automation/
│── src/
│   ├── main/
│   │   └── java/com/parabank/
│   │       ├── managers/        # Driver setup & config
│   │       ├── pages/           # Page Objects (POM)
│   │       └── utils/           # Utilities (Excel, ConfigReader, Log)
│   └── test/
│       └── java/com/parabank/tests/  # Test classes (Login, FundsTransfer, BillPay, etc.)
│
│── resources/
│   ├── config.properties        # URL, credentials, browser
│   └── testdata.xlsx            # Test data for DDT
│
│── output/
│   ├── reports/                 # Extent HTML reports
│   └── screenshots/             # Screenshots of failed tests
│
│── pom.xml                      # Maven dependencies
│── testng.xml                   # Default TestNG suite
│── testng-parallel.xml          # Parallel execution suite (Chrome & Firefox)
│── README.txt                   # Project documentation

Features Automated
------------------
- Login (valid & invalid credentials, data-driven)
- Registration (new customer, data-driven via Excel)
- Forgot Login Info
- Logout
- Accounts Overview (verify balances & total)
- Account Details (verify transaction history)
- Funds Transfer (valid transfer, invalid inputs, insufficient funds)
- Bill Pay (valid payee, invalid input)
- Find Transactions (by ID, date, amount)
- Contact Form Submission
- Request Loan (approved/denied loan check)
- Update Profile
- Responsive UI Tests (Desktop / Tablet / Mobile views)

------------
- Extent Report → output/reports/ExtentReport.html
- Includes:
  - Pass/Fail/Skip with stack trace
  - Screenshots for failed tests
  - Execution times
  - Filter by groups/classes

Logging
-------
- Log4j2 used for logging test flow.
- Logs are generated in output/logs/ folder.
- Supports INFO, DEBUG, WARN, ERROR.

Data-Driven Testing
-------------------
- Excel (Apache POI) used for test data.
- Examples:
  - Login credentials
  - Registration details
  - Bill Pay payee details
- File: src/test/resources/testdata.xlsx

Cross Browser & Parallel Testing
--------------------------------
- Supported Browsers: Chrome, Firefox
- Configured via:
  - config.properties → default browser
  - testng-parallel.xml → parallel execution

Configurations
--------------
config.properties
-----------------
base.url=https://parabank.parasoft.com/parabank/index.htm
default.username=john
default.password=demo
browser=chrome

Best Practices Implemented
--------------------------
- Page Object Model (POM)
- Reusable BasePage utilities
- TestNG Listeners for logging & reporting
- Screenshot capture on failure
- ThreadLocal WebDriver (safe for parallel runs)
- Centralized configuration


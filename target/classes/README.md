# UI Automation – SauceDemo (Selenium + TestNG)

## Project Overview
This project contains automated UI tests for the SauceDemo web application  
(https://www.saucedemo.com) using **Selenium WebDriver**, **Java**, and **TestNG**.

The automation suite follows the **Page Object Model (POM)** design pattern and
covers both **happy paths** and **negative scenarios** for critical user flows.

---

## Technologies Used
- Java 11
- Selenium WebDriver
- TestNG
- Maven
- WebDriverManager
- Eclipse IDE

---

## Project Structure
src/test/java
├─ base
│ └─ BaseTest.java
├─ pages
│ ├─ LoginPage.java
│ ├─ ProductsPage.java
│ ├─ CartPage.java
│ └─ CheckoutPage.java
└─ tests
├─ LoginTests.java
├─ NegativeLoginTests.java
├─ LockedOutUserTests.java
├─ CartTests.java
├─ RemoveFromCartTests.java
├─ CartNavigationTests.java
├─ CheckoutTests.java
├─ NegativeCheckoutTests.java
├─ NegativeCheckoutMissingFirstNameTests.java
└─ LogoutTests.java
---

## Test Coverage

### Happy Path Tests
- Valid user login
- Add product to cart
- Remove product from cart
- Navigate between cart and products
- Complete checkout successfully
- Logout

### Negative Tests
- Login with invalid credentials
- Login with locked-out user
- Checkout with missing postal code
- Checkout with missing first name

Total automated UI tests: **10**

---

## Prerequisites
Before running the tests, ensure the following are installed:
- Java JDK 11 or higher
- Maven
- Google Chrome or Microsoft Edge
- Eclipse IDE (recommended)

---

## How to Run the Tests

### Option 1: Run from Eclipse
1. Open the project in Eclipse.
2. Navigate to:
3. Right-click on any test class and select:
4. To run all tests:
- Right-click on the `tests` package
- Select **Run As → TestNG Test**

---

### Option 2: Run using Maven (Command Line)
From the project root directory, run:
saucedemo-automation
├─ pom.xml
├─ README.md
├─ src
│  └─ test
│     └─ java
│        ├─ base
│        │  └─ BaseTest.java
│        ├─ pages
│        │  ├─ LoginPage.java
│        │  ├─ ProductsPage.java
│        │  ├─ CartPage.java
│        │  └─ CheckoutPage.java
│        └─ tests
│           ├─ LoginTests.java
│           ├─ NegativeLoginTests.java
│           ├─ LockedOutUserTests.java
│           ├─ CartTests.java
│           ├─ RemoveFromCartTests.java
│           ├─ CartNavigationTests.java
│           ├─ CheckoutTests.java
│           ├─ NegativeCheckoutTests.java
│           ├─ NegativeCheckoutMissingFirstNameTests.java
│           └─ LogoutTests.java
## Test Coverage

The automated UI test suite covers the most critical user journeys of the SauceDemo application,
focusing on both **functional correctness** and **input validation**.

### Covered Functional Areas

#### Authentication
- Successful login with valid credentials
- Login failure with invalid credentials
- Login restriction for locked-out users

#### Cart Management
- Add product to cart
- Remove product from cart
- Navigate between cart and products page

#### Checkout Process
- Complete checkout successfully with valid information
- Prevent checkout when required fields are missing:
  - Missing postal code
  - Missing first name

#### Session Management
- User logout and session termination

---

### Test Types
- **Happy Path Tests**: Verify correct behavior under valid conditions
- **Negative Tests**: Validate error handling, input validation, and business rules

---

### Test Statistics
- Total automated UI tests: **10**
- Happy path tests: **6**
- Negative tests: **4**

---

### Scope and Limitations
- Tests focus on UI-level functional behavior
- Visual styling and responsiveness are not validated
- Tests are executed on a single browser per run

This coverage ensures confidence in the core business flows while maintaining
test reliability and maintainability.

---

## Browser Configuration
- Browser initialization is handled in `BaseTest.java`
- WebDriver binaries are managed automatically using **WebDriverManager**
- Tests open the browser in maximized mode

---

## Design Principles
- Page Object Model (POM) for maintainability
- Explicit waits for UI stability
- No hard-coded waits (`Thread.sleep`)
- Assertions are located only in test classes

---

## Notes
- Test data used is static and non-sensitive
- The SauceDemo application is a public demo environment
- Tests are designed to be deterministic and repeatable

---

## Author
QA Automation Project – Selenium & TestNG

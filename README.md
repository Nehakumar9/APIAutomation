# API Automation Testing Framework

A robust REST API automation testing framework built with **Java**, **TestNG**, **RestAssured**, and **Extent Reports** for testing the **Petstore API** (User Management endpoints).

---

## 📋 Table of Contents

- [Project Overview](#project-overview)
- [Prerequisites](#prerequisites)
- [Project Structure](#project-structure)
- [Setup & Installation](#setup--installation)
- [Configuration](#configuration)
- [Running Tests](#running-tests)
- [Test Cases](#test-cases)
- [Project Architecture](#project-architecture)
- [Dependencies](#dependencies)
- [Reporting](#reporting)
- [Troubleshooting](#troubleshooting)

---

## 🎯 Project Overview

This project automates testing of **User Management APIs** in the Petstore service. It covers:

- ✅ **Create User** (POST)
- ✅ **Read User** (GET)
- ✅ **Update User** (PUT)
- ✅ **Delete User** (DELETE)

**Key Features:**
- Data-driven testing with Excel support
- Property-based configuration for URL management
- Comprehensive test reporting with Extent Reports
- Logging with Log4j2
- Random data generation using JavaFaker

---

## 📦 Prerequisites

- **Java JDK 21** or higher
- **Gradle 9.3.0** or higher
- **Windows/MacOS/Linux**
- Internet connection (to access Petstore API)

### Verify Installation:
```powershell
java -version
```

---

## 📂 Project Structure

```
APIAutomation/
├── src/
│   ├── main/
│   │   ├── java/org/example/
│   │   │   └── Main.java
│   │   └── resources/
│   └── test/
│       ├── java/api/
│       │   ├── endpoints/
│       │   │   ├── Routes.java                    # Hard-coded URLs
│       │   │   ├── UserEndPoints.java             # API endpoints using Routes
│       │   │   └── UserEndPointsFromProperties.java # API endpoints using properties
│       │   ├── payload/
│       │   │   └── User.java                      # User data model
│       │   ├── test/
│       │   │   ├── UserTest.java                  # Basic test cases
│       │   │   ├── UserFromPropertiesTest.java    # Property-based test cases
│       │   │   └── DataDrivenTests.java           # Excel-driven test cases
│       │   └── utilities/
│       │       ├── ExtentReportManager.java       # Report generation
│       │       ├── DataProviders.java             # TestNG data providers
│       │       └── XLUtility.java                 # Excel reading utility
│       └── resources/
│           ├── testng.xml                        # TestNG configuration
│           ├── routes.properties                 # API endpoint URLs
│           └── log4j2.xml                        # Logging configuration
├── build/                                         # Compiled classes & reports
├── reports/                                       # Generated test reports
├── testData/
│   └── Data.xlsx                                 # Test data Excel file
├── gradle/                                        # Gradle wrapper files
├── build.gradle                                   # Dependencies & build config
├── gradlew / gradlew.bat                         # Gradle wrapper scripts
└── settings.gradle
```

---

## 🚀 Setup & Installation

### 1. Clone/Download the Project
```bash
cd C:\Learning\APIAutomation
```

### 2. Verify Gradle Installation
```powershell
.\gradlew.bat --version
```

### 3. Build the Project
```powershell
.\gradlew.bat clean build
```

### 4. (Optional) Import into IDE
- Open **IntelliJ IDEA** → **File** → **Open** → Select project folder
- Gradle will auto-sync dependencies

---

## ⚙️ Configuration

### API Endpoint URLs (`src/test/resources/routes.properties`)

```properties
post_url=https://petstore.swagger.io/v2/user
get_url=https://petstore.swagger.io/v2/user/{username}
update_url=https://petstore.swagger.io/v2/user/{username}
delete_url=https://petstore.swagger.io/v2/user/{username}
```

### TestNG Configuration (`src/test/resources/testng.xml`)

```xml
<suite name="All Test Suite">
    <listeners>
        <listener class-name="api.utilities.ExtentReportManager"/>
    </listeners>
    <test name="Test">
        <classes>
            <class name="api.test.UserTest"/>
            <class name="api.test.UserFromPropertiesTest"/>
            <!-- <class name="api.test.DataDrivenTests"/> -->
        </classes>
    </test>
</suite>
```

**To enable/disable tests:** Comment/uncomment `<class>` tags

### Logging Configuration (`src/test/resources/log4j2.xml`)

Logs are generated in `logs/automation.log`

---

## 🧪 Running Tests

### Option 1: Run All Tests (Clean Build)
```powershell
.\gradlew.bat clean test
```

### Option 2: Run Tests Without Cache
```powershell
.\gradlew.bat test --no-build-cache
```

### Option 3: Run Specific Test Class
```powershell
.\gradlew.bat test --tests "api.test.UserFromPropertiesTest"
```

### Option 4: Run from IDE
- Right-click on test file → **Run 'TestClassName'**
- Or use IDE test runner

### Option 5: Run with Maven (if configured)
```bash
mvn test
```

---

## 📝 Test Cases

### UserTest.java (Hard-coded URLs)
Tests using URLs defined in `Routes.java`

| Test | Method | Purpose |
|------|--------|---------|
| `testPostUser()` | POST | Create a new user |
| `testGetUserByName()` | GET | Retrieve user by username |
| `testUpdateUserByName()` | PUT | Update user information |
| `testDeleteUserByName()` | DELETE | Delete user |

### UserFromPropertiesTest.java (Property-based URLs)
Tests using URLs from `routes.properties` file

| Test | Method | Purpose |
|------|--------|---------|
| `testPostUser()` | POST | Create user using properties |
| `testGetUserByName()` | GET | Read user using properties |
| `testUpdateUserByName()` | PUT | Update user using properties |
| `testDeleteUserByName()` | DELETE | Delete user using properties |

### DataDrivenTests.java (Excel-based)
Tests with data from `testData/Data.xlsx`

---

## 🏗️ Project Architecture

### Design Pattern: **Page Object Model (POM) Variant**

```
Test Classes → Endpoint Classes → REST Assured API Calls
    ↓              ↓
UserTest      UserEndPoints
                  ↓
            Routes / Properties
                  ↓
            Petstore API
```

### Key Components:

1. **Payload Classes** (`User.java`)
   - POJO representing request/response data
   - Uses Jackson annotations for JSON serialization

2. **Endpoint Classes** (`UserEndPoints.java`, `UserEndPointsFromProperties.java`)
   - Methods for each API operation
   - Returns `Response` object from RestAssured

3. **Test Classes** (`UserTest.java`, `UserFromPropertiesTest.java`)
   - TestNG test methods
   - Uses `@BeforeClass`, `@Test`, `@Test(dependsOnMethods)`
   - Assertions on response status & data

4. **Utilities**
   - `ExtentReportManager`: Generates HTML reports
   - `XLUtility`: Reads Excel test data
   - `DataProviders`: Provides test data to tests

---

## 📚 Dependencies

| Dependency | Version | Purpose |
|------------|---------|---------|
| TestNG | 7.10.2 | Test framework & assertions |
| RestAssured | 5.1.1 | HTTP request/response handling |
| Jackson Databind | 2.17.0 | JSON serialization |
| JavaFaker | 1.0.2 | Random test data generation |
| Apache POI | 5.2.5 | Excel file reading |
| Log4j2 | 2.23.1 | Logging framework |
| Extent Reports | 5.1.1 | HTML test reporting |
| SLF4J | 1.7.36 | Logging bridge |

See `build.gradle` for complete dependency list.

---

## 📊 Reporting

### Extent Reports

**Report Location:** `reports/Test-Report-[timestamp].html`

**Features:**
- ✅ Pass/Fail status with timestamps
- ✅ Test categories & groups
- ✅ System information (OS, Java version)
- ✅ Dark theme UI
- ✅ Pass/Fail/Skip statistics

**View Report:**
1. Run tests: `.\gradlew.bat clean test`
2. Open: `reports/Test-Report-*.html` in browser

### Console Logging

Tests log to console and `logs/automation.log` with:
- INFO: Test execution flow
- ERROR: Assertion failures
- DEBUG: Response details

---

## 🐛 Troubleshooting

### Issue: Tests Not Running (UP-TO-DATE)
**Cause:** Gradle cache
**Solution:**
```powershell
.\gradlew.bat clean test
```

### Issue: API Returns 301 (Moved Permanently)
**Cause:** Endpoint URL is incorrect or server redirects
**Check:** `src/test/resources/routes.properties`
```properties
post_url=https://petstore.swagger.io/v2/user
```

### Issue: JsonProperty Serialization Errors
**Cause:** Missing Jackson databind dependency
**Check:** `build.gradle` includes:
```groovy
implementation 'com.fasterxml.jackson.core:jackson-databind:2.17.0'
```

### Issue: SLF4J Warning in Console
**Cause:** Missing SLF4J implementation
**Solution:** Already included:
```groovy
testImplementation 'org.slf4j:slf4j-simple:1.7.36'
```

### Issue: Excel File Not Found
**Path:** `testData/Data.xlsx`
**Ensure:** File exists in project root

### Issue: Report Not Generated
**Check:** `ExtentReportManager` is in `testng.xml`:
```xml
<listener class-name="api.utilities.ExtentReportManager"/>
```

---

## 📝 Usage Examples

### Example 1: Run All Tests
```powershell
cd C:\Learning\APIAutomation
.\gradlew.bat clean test
```

### Example 2: Run Single Test
```powershell
.\gradlew.bat test --tests "api.test.UserFromPropertiesTest.testPostUser"
```

### Example 3: Enable Data-Driven Tests
Edit `src/test/resources/testng.xml`:
```xml
<class name="api.test.DataDrivenTests"/>
```
Then run:
```powershell
.\gradlew.bat clean test
```

---

## 🔗 API Reference

### Petstore User API

**Base URL:** `https://petstore.swagger.io/v2`

#### Create User
```
POST /user
Content-Type: application/json

{
  "id": 123,
  "username": "john_doe",
  "firstName": "John",
  "lastName": "Doe",
  "email": "john@example.com",
  "password": "password123",
  "phone": "1234567890",
  "userStatus": 0
}
```

#### Get User
```
GET /user/{username}
```

#### Update User
```
PUT /user/{username}
Content-Type: application/json
```

#### Delete User
```
DELETE /user/{username}
```

---

## ✅ Checklist Before Running Tests

- [ ] Java 21 installed: `java -version`
- [ ] Gradle installed: `.\gradlew.bat --version`
- [ ] Project synced: `.\gradlew.bat build`
- [ ] `routes.properties` has correct URLs
- [ ] `testng.xml` has enabled test classes
- [ ] Excel file exists: `testData/Data.xlsx`
- [ ] Internet connection available

---

## 📞 Support

For issues or questions:
1. Check logs: `logs/automation.log`
2. View Extent Reports: `reports/Test-Report-*.html`
3. Verify configuration in `build.gradle`
4. Ensure API endpoint is accessible

---

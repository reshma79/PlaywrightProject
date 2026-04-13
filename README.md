# 🎭 Playwright Automation Framework (Java + TestNG + ReportPortal)

## 📌 Overview

This project is an end-to-end test automation framework built using **Playwright (Java)** and **TestNG**, designed with a **keyword-driven + Page Object Model (POM)** approach.

The framework supports scalable UI automation, reusable components, and integrates with **ReportPortal** for advanced reporting and analytics.

---

## 🚀 Tech Stack

* Java
* Playwright (Java)
* TestNG
* Maven
* ReportPortal
* Log4j (Logging)

---

## 📁 Project Structure

```
src/
 ├── base/          # Browser & Playwright initialization
 ├── pages/         # Page Object Model classes / Page operations / UI actions
 ├── execution/     # DriverScript (keyword execution engine)
 ├── utils/         # Utility classes (wait, path, etc.)
 ├── testdata/      # Test data (Excel / JSON)
 ├── config/        # Configuration files
```

---

## 🧪 Framework Design

### ✔ Keyword-Driven Approach

* Test steps are defined in external data (Excel/JSON)
* Actions mapped to reusable keyword methods

### ✔ Page Object Model (POM)

* UI locators and actions are separated from test logic

### ✔ Modular Architecture

* Easy to extend for new features and test cases

---

## ▶️ How to Run Tests

### 1. Install Dependencies

```
mvn clean install
```

### 2. Run Tests

```
mvn test
```

### 3. Run Specific Suite (TestNG XML)

```
mvn test -DsuiteXmlFile=testng.xml
```

---

## 🔐 Test Scenarios Covered

* Login / Logout
* Add Employee (PIM Module)
* Search Employee
* Admin User Creation
* End-to-End Flow
* Dashboard Validation (UI + widgets + charts)

---

## 📊 Reporting (ReportPortal Integration)

This framework is integrated with **ReportPortal** for real-time reporting and analytics.

### ✔ Features

* Live test execution tracking
* Centralized reporting dashboard
* Logs, screenshots, and failure analysis
* Historical trend analysis

### ✔ Configuration

Update `reportportal.properties`:

```
rp.endpoint = http://<reportportal-url>/api/v1
rp.api.key = <your-api-key>
rp.launch = Playwright Test Execution
rp.project = <your-project-name>
rp.enable = true
rp.description = <your-project-description>
rp.attributes = <your-build-attributes>
```

### ✔ TestNG Listener Integration

```
@Listeners({com.epam.reportportal.testng.ReportPortalTestNGListener.class})
```

---

## 📸 Screenshot Capture

* Screenshots captured on failure
* Stored under `/screenshots` directory

---

## 🔧 Key Features

* ✅ Playwright Java-based automation
* ✅ Keyword-driven framework
* ✅ Data-driven testing
* ✅ Cross-browser support (Chromium, Firefox, WebKit)
* ✅ Auto-wait handling (Playwright built-in)
* ✅ Screenshot on failure
* ✅ Logging with Log4j
* ✅ ReportPortal integration

---

## 🧠 Advanced Capabilities

* Dynamic locator handling
* Image validation (UI + backend)
* Session-based authentication handling
* Reusable utility classes

---

## 🚀 Future Enhancements

* CI/CD integration (GitHub Actions / Jenkins)
* Allure Reporting
* Parallel execution support
* API + UI integration testing
* Docker execution
* Retry mechanism for flaky tests

---

## 📦 Sample Command for CI

```
mvn clean test -Drp.enable=true
```

---

## 👩‍💻 Author

**Reshma Pikle**

---

## ⭐ How to Use

1. Clone the repository
2. Update configuration files
3. Execute tests using Maven
4. View results in ReportPortal

---

## 📌 Notes

* Ensure ReportPortal server is up and running
* Update credentials before execution
* Recommended to run in headed mode during debugging

---

# DemoQA Book Store Automation Test Suite

## Project Overview

This project contains automated test scripts for testing the DemoQA Book Store application. The automation framework is built using **Selenium WebDriver** with **Java** and **TestNG** for test execution and assertions.

## 📋 Assignment Description

This test suite was developed as part of a UI automation assignment for FinacPlus. The test validates the complete user journey from login to book search and data extraction.

## 🎯 Test Scope

The automation covers the following test scenarios:
- User authentication and login validation
- Navigation to Book Store Application
- Book search functionality
- Data extraction and file export (CSV format)
- User logout functionality

## 🛠️ Technology Stack

- **Language**: Java 17
- **Automation Framework**: Selenium WebDriver 4.38.0
- **Test Framework**: TestNG 7.11.0
- **Build Tool**: Maven
- **Browser**: Google Chrome
- **IDE**: Any Java-compatible IDE (Eclipse, IntelliJ IDEA, VS Code)

## 📁 Project Structure

```
selenium-ui-automation/
├── src/
│   └── Assignment.java          # Main test automation script
├── pom.xml                       # Maven configuration file
├── README.md                     # Project documentation
├── TEST_PLAN.md                  # Detailed test plan
├── TEST_RESULTS.md               # Test execution results
├── SETUP_INSTRUCTIONS.md         # Environment setup guide
├── PROJECT_STRUCTURE.md          # Architecture documentation
└── test-results/                 # Test execution reports
    └── screenshots/              # Test execution screenshots (if any)
```

## 🚀 Quick Start

### Prerequisites

1. **Java Development Kit (JDK)** - Version 17 or higher
2. **Maven** - Version 3.6 or higher
3. **Google Chrome Browser** - Latest stable version
4. **ChromeDriver** - Compatible with Chrome version (automatically managed by Selenium)

### Installation Steps

1. Clone or download the project repository
2. Ensure Java and Maven are installed and configured in your system PATH
3. Navigate to the project directory:
   ```bash
   cd selenium-ui-automation
   ```
4. Build the project using Maven:
   ```bash
   maven clean compile
   ```

### Execution

#### Using Command Line
```bash
# Compile the project
maven compile

# Run the test (execute the main method)
maven exec:java -Dexec.mainClass="Assignment"
```

#### Using IDE
1. Open the project in your preferred Java IDE
2. Navigate to `src/Assignment.java`
3. Run the `main` method directly

## 📝 Test Configuration

### Application Under Test
- **URL**: https://demoqa.com/
- **Test User**: Manual registration required (not automated)
  - Username: `henna12`
  - Password: `Password@123`

### Test Data
- **Search Book Title**: "Learning JavaScript Design Patterns"

### Output
- **CSV File**: `bookDetails.csv` (generated in project root directory)
- **CSV Format**: 
  ```csv
  Title,Author,Publisher
  "Learning JavaScript Design Patterns","Author Name","Publisher Name"
  ```

## ✅ Test Cases Coverage

| Test Case ID | Description | Status |
|--------------|-------------|--------|
| TC-001 | User Login Validation | ✅ Implemented |
| TC-002 | Username Display Verification | ✅ Implemented |
| TC-003 | Navigation to Book Store | ✅ Implemented |
| TC-004 | Book Search Functionality | ✅ Implemented |
| TC-005 | Search Result Validation | ✅ Implemented |
| TC-006 | Data Extraction (Title, Author, Publisher) | ✅ Implemented |
| TC-007 | CSV File Generation | ✅ Implemented |
| TC-008 | User Logout | ✅ Implemented |

## 📊 Test Execution Flow

1. Navigate to DemoQA login page
2. Enter user credentials
3. Validate successful login and username display
4. Navigate to Book Store Application
5. Search for specified book title
6. Validate search results
7. Extract book details (Title, Author, Publisher)
8. Export data to CSV file
9. Logout from application

## 📈 Test Results

Detailed test execution results can be found in [TEST_RESULTS.md](./TEST_RESULTS.md)

## 🔍 Key Features

- ✅ Explicit waits for better stability
- ✅ Assertions for test validation
- ✅ Data extraction and file export
- ✅ Clean code structure
- ✅ Proper error handling
- ✅ Console logging for debugging

## 📚 Documentation

- [Test Plan](./TEST_PLAN.md) - Comprehensive test planning document
- [Setup Instructions](./SETUP_INSTRUCTIONS.md) - Detailed environment setup guide
- [Project Structure](./PROJECT_STRUCTURE.md) - Architecture and code organization
- [Test Results](./TEST_RESULTS.md) - Execution results and analysis

## 🐛 Known Limitations

1. Manual user registration is required before test execution
2. Test data is hardcoded (username/password)
3. ChromeDriver compatibility depends on Chrome browser version

## 🔒 Security Notes

⚠️ **Important**: Credentials are hardcoded in the test script for assignment purposes. In a production environment, credentials should be:
- Stored in secure configuration files
- Managed through environment variables
- Retrieved from secure vault systems

## 👤 Author

**Henna Jalwa**  
*Automation Test Engineer*  
Assignment for FinacPlus

## 📅 Version History

| Version | Date | Description |
|---------|------|-------------|
| 1.0.0 | 2024 | Initial release - Assignment submission |

## 📄 License

This project is created for assessment purposes.

---

**Note**: This automation suite is designed specifically for the DemoQA application and follows best practices for UI automation testing.


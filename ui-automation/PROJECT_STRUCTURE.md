# Project Structure and Architecture

## Document Information

| Field | Details |
|-------|---------|
| **Project Name** | DemoQA Book Store Automation Test |
| **Document Version** | 1.0 |
| **Created By** | Henna Jalwa |
| **Last Updated** | 2024 |

---

## Project Overview

This document describes the architecture, structure, and organization of the Selenium automation test project for the DemoQA Book Store application.

---

## Directory Structure

```
ui-automation/
├── selenium-ui-automation/
│   ├── src/
│   │   └── Assignment.java              # Main test automation script
│   ├── pom.xml                          # Maven configuration and dependencies
│   ├── target/                          # Compiled classes and build artifacts
│   │   ├── classes/
│   │   │   └── Assignment.class         # Compiled Java bytecode
│   │   └── test-classes/
│   ├── bin/                             # Eclipse build output (if using Eclipse)
│   ├── .gitignore                       # Git ignore rules
│   └── bookDetails.csv                  # Generated output file (after execution)
├── README.md                            # Project overview and quick start guide
├── TEST_PLAN.md                         # Comprehensive test plan document
├── TEST_RESULTS.md                      # Test execution results and analysis
├── SETUP_INSTRUCTIONS.md                # Environment setup and execution guide
├── PROJECT_STRUCTURE.md                 # This document
└── test-results/                        # Test execution reports (optional)
    └── screenshots/                     # Test execution screenshots (optional)
```

---

## File Descriptions

### Core Application Files

#### `src/Assignment.java`
- **Type**: Java Source File
- **Purpose**: Main test automation script containing all test logic
- **Key Components**:
  - Browser initialization and navigation
  - Login functionality
  - Book search and data extraction
  - CSV file generation
  - Test assertions and validations
- **Lines of Code**: 84
- **Dependencies**: Selenium WebDriver, TestNG, Java IO

#### `pom.xml`
- **Type**: Maven Project Object Model (POM)
- **Purpose**: Project configuration and dependency management
- **Key Configuration**:
  - Project metadata (groupId, artifactId, version)
  - Dependencies (Selenium, TestNG)
  - Build configuration (Java 17, compiler plugin)
- **Dependencies**:
  - `org.seleniumhq.selenium:selenium-java:4.38.0`
  - `org.testng:testng:7.11.0`

### Documentation Files

#### `README.md`
- **Purpose**: Project overview, quick start guide, and main documentation
- **Contents**:
  - Project description
  - Technology stack
  - Quick start instructions
  - Test coverage summary
  - Links to other documents

#### `TEST_PLAN.md`
- **Purpose**: Comprehensive test planning document
- **Contents**:
  - Test objectives and scope
  - Test cases (11 detailed test cases)
  - Test strategy and approach
  - Environment requirements
  - Risk mitigation

#### `TEST_RESULTS.md`
- **Purpose**: Test execution results and analysis
- **Contents**:
  - Executive summary
  - Individual test case results
  - Performance metrics
  - Issues and observations
  - Conclusion

#### `SETUP_INSTRUCTIONS.md`
- **Purpose**: Detailed setup and execution guide
- **Contents**:
  - Prerequisites
  - Installation steps
  - Configuration
  - Execution methods
  - Troubleshooting

#### `PROJECT_STRUCTURE.md`
- **Purpose**: Architecture and structure documentation (this file)
- **Contents**:
  - Directory structure
  - File descriptions
  - Code architecture
  - Design patterns

### Configuration Files

#### `.gitignore`
- **Purpose**: Git version control ignore rules
- **Contents**:
  - Compiled classes
  - IDE files
  - Build artifacts
  - Generated output files
  - OS-specific files

---

## Code Architecture

### Class Structure

```
Assignment
├── main(String[] args)
    ├── Browser Initialization
    ├── Login Flow
    ├── Validation Flow
    ├── Navigation Flow
    ├── Search Flow
    ├── Data Extraction
    ├── File Generation
    └── Cleanup
```

### Code Flow Diagram

```
START
  ↓
Launch Chrome Browser
  ↓
Navigate to Login Page
  ↓
Enter Credentials & Login
  ↓
Validate Username Display
  ↓
Navigate to Book Store
  ↓
Search for Book
  ↓
Validate Search Results
  ↓
Extract Book Details
  ↓
Generate CSV File
  ↓
Logout & Close Browser
  ↓
END
```

---

## Design Patterns and Principles

### 1. **Linear Test Flow**
- Sequential execution of test steps
- Each step depends on previous step completion
- Simple and straightforward approach

### 2. **Explicit Waits**
- Uses `WebDriverWait` for element synchronization
- Reduces flakiness compared to hard-coded sleeps
- Timeout configuration: 10 seconds

### 3. **Assertions**
- Uses TestNG `Assert.assertEquals()` for validation
- Critical validations at key checkpoints
- Provides clear failure messages

### 4. **Resource Management**
- Try-with-resources for FileWriter (automatic closing)
- Proper browser cleanup with `driver.quit()`
- Exception handling with try-catch blocks

### 5. **Data Extraction**
- XPath locators for dynamic data extraction
- Relative XPath for finding related elements
- Case-insensitive string comparison

---

## Dependencies and Libraries

### External Dependencies

#### Selenium WebDriver (4.38.0)
- **Purpose**: Browser automation framework
- **Components Used**:
  - `WebDriver` interface
  - `ChromeDriver` implementation
  - `WebElement` for element interaction
  - `By` for element location strategies
  - `JavascriptExecutor` for scrolling
  - `WebDriverWait` and `ExpectedConditions` for synchronization

#### TestNG (7.11.0)
- **Purpose**: Testing framework
- **Components Used**:
  - `Assert` class for assertions

#### Java Standard Library
- **java.io**: File operations (FileWriter, IOException)
- **java.time**: Duration for wait timeouts

### Dependency Management
- Managed through Maven (`pom.xml`)
- Automatic dependency resolution
- Version compatibility handled by Maven

---

## Code Organization

### Sections in Assignment.java

1. **Imports** (Lines 1-11)
   - All necessary imports for Selenium, TestNG, and Java IO

2. **Class Declaration** (Line 13)
   - Public class `Assignment`

3. **Main Method** (Line 14)
   - Entry point for test execution

4. **Browser Setup** (Lines 16-22)
   - ChromeDriver initialization
   - Navigation and window management
   - JavaScript execution for scrolling

5. **Login Section** (Lines 24-36)
   - Credential input
   - Login action
   - Username validation

6. **Book Store Navigation** (Lines 38-43)
   - Scroll and wait for button
   - Click navigation button

7. **Book Search** (Lines 45-56)
   - Scroll to search box
   - Enter search term
   - Wait for results

8. **Data Extraction** (Lines 58-64)
   - Extract Title, Author, Publisher
   - Console output

9. **CSV Generation** (Lines 66-75)
   - File creation
   - Header and data writing
   - Success message

10. **Cleanup** (Lines 80-82)
    - Logout action
    - Browser closure

---

## Element Location Strategies

### Locators Used

| Element | Locator Type | Locator Value |
|---------|-------------|---------------|
| Username Field | ID | `userName` |
| Password Field | ID | `password` |
| Login Button | ID | `login` |
| Username Display | ID | `userName-value` |
| Go To Book Store | ID | `gotoStore` |
| Search Box | ID | `searchBox` |
| Book Title Link | XPath | `//a[text()='Learning JavaScript Design Patterns']` |
| Author (from row) | XPath | `//a[text()='...']/ancestor::div[@role='row']//div[3]` |
| Publisher (from row) | XPath | `//a[text()='...']/ancestor::div[@role='row']//div[4]` |
| Submit/Logout | ID | `submit` |

### Locator Strategy
- **Primary**: ID locators (most stable)
- **Secondary**: XPath for dynamic and relative elements
- **Relative XPath**: Used for finding related elements in table rows

---

## Synchronization Strategy

### Wait Strategies

1. **Explicit Waits** (Recommended)
   - `WebDriverWait` with `Duration.ofSeconds(10)`
   - Used for: Username visibility, Button clickability, Book visibility

2. **Thread.sleep()** (Used for stability)
   - Used after navigation and scrolling
   - Not recommended but present for stability

### Wait Implementation
```java
WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("elementId")));
```

---

## Data Flow

### Input Data
- **Username**: `henna12` (hardcoded)
- **Password**: `Password@123` (hardcoded)
- **Search Term**: `"Learning JavaScript Design Patterns"` (hardcoded)

### Output Data
- **Console Output**: 
  - Username display
  - Book details (Title, Author, Publisher)
  - File location message

- **CSV File**: `bookDetails.csv`
  - Format: `Title,Author,Publisher`
  - Location: Project root directory

---

## Error Handling

### Current Implementation
- Basic exception handling for file operations
- Implicit error handling through TestNG assertions
- Browser cleanup in finally block (implicit)

### Exception Types Handled
- `InterruptedException`: Sleep interruptions
- `IOException`: File write operations

---

## Performance Considerations

### Execution Time
- **Total**: ~45 seconds
- **Breakdown**:
  - Browser launch: 2s
  - Login: 3s
  - Navigation: 2s
  - Search: 5s
  - Data extraction: 2s
  - File generation: 1s

### Optimization Opportunities
- Replace `Thread.sleep()` with explicit waits
- Reduce scroll operations if not needed
- Parallel execution (if multiple test cases)

---

## Extensibility

### Potential Enhancements
1. **Test Data Externalization**
   - Properties files for credentials
   - Excel/CSV for test data
   - JSON configuration

2. **Page Object Model (POM)**
   - Separate page classes
   - Reusable element locators
   - Better maintainability

3. **Reporting**
   - Extent Reports
   - Allure Reports
   - Screenshot on failure

4. **Configuration Management**
   - Browser selection
   - URL configuration
   - Timeout configuration

5. **Logging Framework**
   - Log4j or SLF4J
   - Detailed execution logs
   - Log levels

---

## Best Practices Implemented

✅ **Code Quality**:
- Clean, readable code
- Meaningful variable names
- Proper code structure

✅ **Test Framework**:
- Assertions for validation
- Explicit waits for stability
- Proper resource cleanup

✅ **Documentation**:
- Comprehensive documentation
- Clear comments
- Detailed test plan

✅ **Output Management**:
- Structured CSV output
- Console logging
- File generation

---

## Version Control

### Recommended Git Workflow
```bash
# Initial setup
git init
git add .
git commit -m "Initial commit - DemoQA automation test"

# Ignore patterns (already in .gitignore)
- Compiled classes
- Generated CSV files
- IDE-specific files
- Build artifacts
```

---

## Maintenance Notes

### Regular Maintenance
- Update Selenium version for browser compatibility
- Update ChromeDriver when Chrome updates
- Review and update element locators if UI changes
- Monitor test execution time

### Known Limitations
- Hardcoded test data
- Single browser support (Chrome)
- No screenshot capture on failure
- Limited error reporting

---

## Conclusion

This project follows a straightforward, linear test automation approach suitable for the assignment requirements. The code is well-structured, documented, and ready for execution. The architecture supports easy understanding and maintenance.

---

**Document Status**: ✅ Complete  
**Last Updated**: 2024


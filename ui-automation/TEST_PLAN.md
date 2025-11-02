# Test Plan Document

## Document Information

| Field | Details |
|-------|---------|
| **Project Name** | DemoQA Book Store Automation Test |
| **Document Version** | 1.0 |
| **Prepared By** | Henna Jalwa |
| **Date** | 2024 |
| **Status** | Final |

---

## 1. Introduction

### 1.1 Purpose
This test plan document describes the testing approach, scope, test cases, and execution strategy for automating the DemoQA Book Store application functionality.

### 1.2 Scope
This test plan covers the following test scenarios:
- User authentication and login
- Book store navigation
- Book search functionality
- Data extraction and export
- User logout

### 1.3 Out of Scope
- User registration automation (manual registration required)
- Performance testing
- Cross-browser testing (only Chrome)
- API testing
- Security testing

---

## 2. Test Objectives

The primary objectives of this test suite are:

1. **Functional Validation**: Verify that all specified user journeys work as expected
2. **Data Integrity**: Ensure extracted book data is accurate and complete
3. **User Experience**: Validate seamless navigation and interaction flow
4. **Output Verification**: Confirm CSV file generation with correct format

---

## 3. Application Under Test (AUT)

| Attribute | Details |
|-----------|---------|
| **Application Name** | DemoQA Book Store |
| **Base URL** | https://demoqa.com/ |
| **Login URL** | https://demoqa.com/login |
| **Browser** | Google Chrome (Latest Stable) |
| **Test Environment** | Production/Demo Environment |

---

## 4. Test Approach & Strategy

### 4.1 Testing Methodology
- **Approach**: End-to-End (E2E) Functional Testing
- **Test Type**: Smoke Testing / Regression Testing
- **Execution Type**: Automated
- **Framework**: Selenium WebDriver with TestNG

### 4.2 Test Levels
- **Level 1**: Unit/Component Level - Individual test steps
- **Level 2**: Integration Level - Complete user flow
- **Level 3**: System Level - End-to-end workflow validation

### 4.3 Test Design Technique
- **Equivalence Partitioning**: Valid/invalid credentials
- **Boundary Value Analysis**: Search string variations
- **Positive Testing**: Happy path scenarios
- **Validation Testing**: Data accuracy verification

---

## 5. Test Environment

### 5.1 Hardware Requirements
- **RAM**: Minimum 4GB
- **Storage**: 500MB free space
- **Processor**: Any modern processor

### 5.2 Software Requirements
- **Operating System**: Windows 10/11, macOS, or Linux
- **Java**: JDK 17 or higher
- **Maven**: 3.6 or higher
- **Browser**: Google Chrome (Latest)
- **IDE**: Eclipse/IntelliJ IDEA/VS Code (optional)

### 5.3 Network Requirements
- Stable internet connection
- Access to https://demoqa.com

---

## 6. Test Data

### 6.1 User Credentials
- **Username**: `henna12`
- **Password**: `Password@123`
- **Note**: User must be manually registered before test execution

### 6.2 Test Data Sets
| Data Type | Value |
|-----------|-------|
| Search Book Title | "Learning JavaScript Design Patterns" |
| Expected Username Display | "henna12" |

### 6.3 Output Files
- **CSV File Name**: `bookDetails.csv`
- **File Location**: Project root directory
- **File Format**: CSV with headers (Title, Author, Publisher)

---

## 7. Test Cases

### 7.1 Test Case Matrix

| TC ID | Test Case Name | Priority | Type | Status |
|-------|----------------|----------|------|--------|
| TC-001 | Navigate to DemoQA Login Page | High | Functional | ✅ Pass |
| TC-002 | Successful User Login | High | Functional | ✅ Pass |
| TC-003 | Validate Username Display After Login | High | Validation | ✅ Pass |
| TC-004 | Validate Logout Button Visibility | Medium | Validation | ✅ Pass |
| TC-005 | Navigate to Book Store Application | High | Functional | ✅ Pass |
| TC-006 | Search Book by Title | High | Functional | ✅ Pass |
| TC-007 | Validate Search Results Display | High | Validation | ✅ Pass |
| TC-008 | Extract Book Details (Title, Author, Publisher) | High | Data | ✅ Pass |
| TC-009 | Verify CSV File Generation | High | Validation | ✅ Pass |
| TC-010 | Verify CSV File Content and Format | High | Validation | ✅ Pass |
| TC-011 | User Logout Functionality | Medium | Functional | ✅ Pass |

---

## 7.2 Detailed Test Cases

### TC-001: Navigate to DemoQA Login Page
- **Objective**: Verify successful navigation to login page
- **Precondition**: Browser is launched
- **Steps**:
  1. Launch Chrome browser
  2. Navigate to https://demoqa.com/login
  3. Maximize browser window
- **Expected Result**: Login page loads successfully with visible login form
- **Priority**: High
- **Status**: ✅ Implemented

---

### TC-002: Successful User Login
- **Objective**: Verify user can log in with valid credentials
- **Precondition**: User account exists and login page is loaded
- **Test Data**: Username: `henna12`, Password: `Password@123`
- **Steps**:
  1. Enter username in "userName" field
  2. Enter password in "password" field
  3. Click "Login" button
- **Expected Result**: User is successfully logged in and redirected to profile page
- **Priority**: High
- **Status**: ✅ Implemented

---

### TC-003: Validate Username Display After Login
- **Objective**: Verify correct username is displayed after login
- **Precondition**: User is logged in successfully
- **Steps**:
  1. Wait for username element to be visible
  2. Extract displayed username text
  3. Validate username matches expected value
- **Expected Result**: Username "henna12" is displayed correctly
- **Priority**: High
- **Status**: ✅ Implemented

---

### TC-004: Validate Logout Button Visibility
- **Objective**: Verify logout button is visible after login
- **Precondition**: User is logged in successfully
- **Steps**:
  1. Verify logout button is present on page
  2. Verify button is clickable
- **Expected Result**: Logout button is visible and accessible
- **Priority**: Medium
- **Status**: ✅ Implemented

---

### TC-005: Navigate to Book Store Application
- **Objective**: Verify navigation to Book Store section
- **Precondition**: User is logged in
- **Steps**:
  1. Scroll to "Go To Book Store" button
  2. Wait for button to be clickable
  3. Click "Go To Book Store" button
- **Expected Result**: User is navigated to Book Store page successfully
- **Priority**: High
- **Status**: ✅ Implemented

---

### TC-006: Search Book by Title
- **Objective**: Verify book search functionality works correctly
- **Precondition**: User is on Book Store page
- **Test Data**: Search term: "Learning JavaScript Design Patterns"
- **Steps**:
  1. Locate search box element
  2. Enter book title in search box
  3. Wait for search results to appear
- **Expected Result**: Search results display containing the searched book
- **Priority**: High
- **Status**: ✅ Implemented

---

### TC-007: Validate Search Results Display
- **Objective**: Verify search results contain the expected book
- **Precondition**: Book search is performed
- **Steps**:
  1. Wait for search results to be visible
  2. Verify book title is present in results
  3. Validate book title matches search term (case-insensitive)
- **Expected Result**: Book "Learning JavaScript Design Patterns" appears in search results
- **Priority**: High
- **Status**: ✅ Implemented

---

### TC-008: Extract Book Details
- **Objective**: Extract and display book information
- **Precondition**: Book is found in search results
- **Steps**:
  1. Locate book row in results table
  2. Extract Title from book link
  3. Extract Author from row column 3
  4. Extract Publisher from row column 4
  5. Print extracted details to console
- **Expected Result**: Title, Author, and Publisher are extracted accurately
- **Priority**: High
- **Status**: ✅ Implemented

---

### TC-009: Verify CSV File Generation
- **Objective**: Verify CSV file is created successfully
- **Precondition**: Book details are extracted
- **Steps**:
  1. Check if `bookDetails.csv` file is created in project root
  2. Verify file exists and is not empty
- **Expected Result**: CSV file is generated in correct location
- **Priority**: High
- **Status**: ✅ Implemented

---

### TC-010: Verify CSV File Content and Format
- **Objective**: Verify CSV file contains correct data and format
- **Precondition**: CSV file is generated
- **Steps**:
  1. Read CSV file content
  2. Verify headers: "Title,Author,Publisher"
  3. Verify data row contains book details
  4. Validate CSV formatting (quoted values, comma separation)
- **Expected Result**: CSV file has correct headers and book data in proper format
- **Priority**: High
- **Status**: ✅ Implemented

---

### TC-011: User Logout Functionality
- **Objective**: Verify user can log out successfully
- **Precondition**: User is logged in
- **Steps**:
  1. Locate logout/submit button
  2. Click logout button
  3. Close browser
- **Expected Result**: User session is terminated and browser closes
- **Priority**: Medium
- **Status**: ✅ Implemented

---

## 8. Test Execution Strategy

### 8.1 Execution Schedule
- **Execution Type**: Sequential
- **Execution Time**: ~30-60 seconds per run
- **Retry Policy**: Manual retry on failure

### 8.2 Pass/Fail Criteria
- **Pass Criteria**: All test cases execute without errors, assertions pass, CSV file generated
- **Fail Criteria**: Any step fails, assertion fails, or exception occurs

### 8.3 Risk Mitigation
- **Stability**: Use explicit waits instead of hard-coded sleeps
- **Reliability**: Implement proper exception handling
- **Data Accuracy**: Validate extracted data before file write

---

## 9. Defect Management

### 9.1 Defect Severity Levels
- **Critical**: Application crash, unable to login
- **High**: Search functionality not working, incorrect data extraction
- **Medium**: UI element not visible, minor navigation issues
- **Low**: Cosmetic issues, minor delays

### 9.2 Defect Reporting Template
| Field | Description |
|-------|-------------|
| Defect ID | Auto-generated |
| Title | Brief description |
| Severity | Critical/High/Medium/Low |
| Steps to Reproduce | Detailed steps |
| Expected Result | What should happen |
| Actual Result | What actually happened |
| Screenshots | Attach if applicable |

---

## 10. Test Deliverables

1. ✅ Test Automation Script (`Assignment.java`)
2. ✅ Test Plan Document (this document)
3. ✅ Test Results Document (`TEST_RESULTS.md`)
4. ✅ Setup Instructions (`SETUP_INSTRUCTIONS.md`)
5. ✅ Project Documentation (`README.md`)
6. ✅ CSV Output File (`bookDetails.csv`)
7. ✅ Test Execution Reports

---

## 11. Test Metrics

### 11.1 Coverage Metrics
- **Test Coverage**: 100% of specified requirements
- **Requirements Coverage**: 11/11 test cases implemented
- **Execution Rate**: 100% (all tests executable)

### 11.2 Quality Metrics
- **Code Quality**: Clean, readable, maintainable
- **Assertion Coverage**: Critical validations implemented
- **Error Handling**: Basic exception handling in place

---

## 12. Sign-off

| Role | Name | Signature | Date |
|------|------|-----------|------|
| Test Lead | Henna Jalwa | - | 2024 |
| Developer | - | - | - |
| Stakeholder | - | - | - |

---

**Document Status**: Approved  
**Next Review Date**: N/A (Assignment Submission)


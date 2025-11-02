# Setup and Execution Instructions

## Document Information

| Field | Details |
|-------|---------|
| **Document Version** | 1.0 |
| **Created By** | Henna Jalwa |
| **Last Updated** | 2024 |
| **Target Audience** | QA Engineers, Testers, Reviewers |

---

## Table of Contents

1. [Prerequisites](#prerequisites)
2. [Installation Steps](#installation-steps)
3. [Configuration](#configuration)
4. [Test Execution](#test-execution)
5. [Troubleshooting](#troubleshooting)
6. [Verification](#verification)

---

## Prerequisites

### 1. System Requirements

#### Minimum Hardware Requirements
- **RAM**: 4GB (8GB recommended)
- **Disk Space**: 500MB free space
- **Processor**: Any modern multi-core processor
- **Internet**: Stable broadband connection

#### Supported Operating Systems
- ✅ Windows 10/11
- ✅ macOS (10.14 or later)
- ✅ Linux (Ubuntu 18.04+, CentOS 7+)

---

### 2. Software Requirements

#### Required Software

| Software | Version | Purpose | Download Link |
|----------|---------|---------|---------------|
| **Java JDK** | 17 or higher | Runtime environment | [Oracle JDK](https://www.oracle.com/java/technologies/downloads/) or [OpenJDK](https://openjdk.org/) |
| **Maven** | 3.6 or higher | Build and dependency management | [Maven Download](https://maven.apache.org/download.cgi) |
| **Google Chrome** | Latest stable | Browser for testing | [Chrome Download](https://www.google.com/chrome/) |
| **IDE (Optional)** | - | Code editor | Eclipse, IntelliJ IDEA, or VS Code |

---

## Installation Steps

### Step 1: Install Java Development Kit (JDK)

#### Windows Installation
1. Download JDK 17 or higher from Oracle or OpenJDK
2. Run the installer and follow the installation wizard
3. Set `JAVA_HOME` environment variable:
   - Right-click "This PC" → Properties → Advanced System Settings
   - Click "Environment Variables"
   - Under "System Variables", click "New"
   - Variable name: `JAVA_HOME`
   - Variable value: `C:\Program Files\Java\jdk-17` (your JDK installation path)
4. Add Java to PATH:
   - Edit "Path" variable in System Variables
   - Add: `%JAVA_HOME%\bin`
5. Verify installation:
   ```powershell
   java -version
   javac -version
   ```
   Expected output: Java version 17 or higher

#### macOS Installation
```bash
# Using Homebrew (recommended)
brew install openjdk@17

# Add to PATH
echo 'export PATH="/usr/local/opt/openjdk@17/bin:$PATH"' >> ~/.zshrc
source ~/.zshrc

# Verify
java -version
```

#### Linux Installation
```bash
# Ubuntu/Debian
sudo apt update
sudo apt install openjdk-17-jdk

# Verify
java -version
```

---

### Step 2: Install Apache Maven

#### Windows Installation
1. Download Maven from https://maven.apache.org/download.cgi
2. Extract to a directory (e.g., `C:\Program Files\Apache\maven`)
3. Set `MAVEN_HOME` environment variable:
   - Variable name: `MAVEN_HOME`
   - Variable value: `C:\Program Files\Apache\maven` (your Maven installation path)
4. Add Maven to PATH:
   - Edit "Path" variable
   - Add: `%MAVEN_HOME%\bin`
5. Verify installation:
   ```powershell
   mvn -version
   ```
   Expected output: Maven version 3.6 or higher

#### macOS Installation
```bash
# Using Homebrew
brew install maven

# Verify
mvn -version
```

#### Linux Installation
```bash
# Ubuntu/Debian
sudo apt install maven

# Verify
mvn -version
```

---

### Step 3: Install Google Chrome Browser

1. Download Chrome from https://www.google.com/chrome/
2. Install Chrome using the standard installer
3. Verify installation by launching Chrome manually
4. **Note**: ChromeDriver will be automatically managed by Selenium WebDriver

---

### Step 4: Verify Prerequisites

Run these commands to verify all prerequisites are installed:

```bash
# Check Java version
java -version

# Check Java compiler
javac -version

# Check Maven version
mvn -version

# Check Chrome (Windows)
chrome --version

# Check Chrome (macOS/Linux)
google-chrome --version
```

**Expected Output**:
```
java version "17.x.x"
javac 17.x.x
Apache Maven 3.8.x
Google Chrome [latest version]
```

---

## Configuration

### Project Setup

1. **Navigate to Project Directory**
   ```bash
   cd "D:\SELENIUM-ASSIGNMENT\Henna Jalwa Finacplus\ui-automation\selenium-ui-automation"
   ```

2. **Verify Project Structure**
   ```
   selenium-ui-automation/
   ├── src/
   │   └── Assignment.java
   ├── pom.xml
   └── ...
   ```

3. **No Additional Configuration Required**
   - Dependencies are managed by Maven (`pom.xml`)
   - ChromeDriver is automatically downloaded by Selenium
   - Test data is configured in the code

---

### Pre-Execution Checklist

Before running the tests, ensure:

- ✅ Java and Maven are installed and in PATH
- ✅ Chrome browser is installed
- ✅ Internet connection is stable
- ✅ User account is manually registered on DemoQA:
  - Visit: https://demoqa.com/register
  - Register with:
    - Username: `henna12`
    - Password: `Password@123`
    - Fill other required fields
  - Complete registration

---

## Test Execution

### Method 1: Using Maven Command Line

#### Step 1: Navigate to Project Directory
```bash
cd "D:\SELENIUM-ASSIGNMENT\Henna Jalwa Finacplus\ui-automation\selenium-ui-automation"
```

#### Step 2: Compile the Project
```bash
mvn clean compile
```

#### Step 3: Execute the Test
```bash
mvn exec:java -Dexec.mainClass="Assignment"
```

**Expected Output**:
```
[INFO] Scanning for projects...
[INFO] Building selenium 0.0.1-SNAPSHOT
[INFO] Compiling...
[INFO] Executing...
Logged in user: henna12
Book found: Learning JavaScript Design Patterns
Author: [Author Name]
Publisher: [Publisher Name]
Book details saved to bookDetails.csv...
[INFO] BUILD SUCCESS
```

---

### Method 2: Using IDE (Eclipse/IntelliJ IDEA)

#### Eclipse
1. **Import Project**:
   - File → Import → Existing Maven Projects
   - Select project directory
   - Click Finish

2. **Run Test**:
   - Right-click on `Assignment.java`
   - Run As → Java Application

#### IntelliJ IDEA
1. **Open Project**:
   - File → Open
   - Select project directory
   - Click OK

2. **Run Test**:
   - Right-click on `Assignment.java`
   - Run 'Assignment.main()'

#### VS Code
1. **Open Folder**: File → Open Folder → Select project directory
2. **Install Extensions**: Java Extension Pack
3. **Run**: Click "Run" button or press F5

---

### Method 3: Using Java Command Line

#### Step 1: Compile
```bash
javac -cp "target/classes;target/dependency/*" src/Assignment.java -d target/classes
```

#### Step 2: Run (after Maven dependency resolution)
```bash
java -cp "target/classes;target/dependency/*" Assignment
```

**Note**: Maven method (Method 1) is recommended as it handles dependencies automatically.

---

## Execution Flow

The test execution follows this sequence:

1. **Browser Launch** (2s)
   - Chrome browser opens
   - Navigates to login page

2. **User Login** (3s)
   - Enters credentials
   - Clicks login button

3. **Validation** (2s)
   - Verifies username display
   - Checks logout button

4. **Navigation** (2s)
   - Goes to Book Store
   - Waits for page load

5. **Search** (5s)
   - Enters book title
   - Waits for results

6. **Data Extraction** (2s)
   - Extracts book details
   - Prints to console

7. **File Generation** (1s)
   - Creates CSV file
   - Writes data

8. **Logout** (1s)
   - Clicks logout
   - Closes browser

**Total Time**: ~45 seconds

---

## Verification

### 1. Verify Test Execution

After execution, verify:

✅ **Console Output Contains**:
```
Logged in user: henna12
Book found: Learning JavaScript Design Patterns
Author: [Author Name]
Publisher: [Publisher Name]
Book details saved to bookDetails.csv at the location: [path]
```

✅ **CSV File Created**:
- Location: `selenium-ui-automation/bookDetails.csv`
- Contains headers: Title, Author, Publisher
- Contains book data row

### 2. Verify CSV File

Open `bookDetails.csv` and verify:

```csv
Title,Author,Publisher
"Learning JavaScript Design Patterns","[Author Name]","[Publisher Name]"
```

### 3. Verify Test Results

Check for:
- ✅ No exception errors in console
- ✅ Browser opened and closed successfully
- ✅ All assertions passed
- ✅ CSV file exists and has content

---

## Troubleshooting

### Common Issues and Solutions

#### Issue 1: "Java not found" or "javac not found"
**Solution**:
- Verify JAVA_HOME is set correctly
- Verify PATH includes Java bin directory
- Restart terminal/command prompt

#### Issue 2: "Maven not found" or "mvn not found"
**Solution**:
- Verify MAVEN_HOME is set correctly
- Verify PATH includes Maven bin directory
- Restart terminal/command prompt

#### Issue 3: "ChromeDriver not found" or Chrome launch fails
**Solution**:
- Ensure Chrome browser is installed
- Update Chrome to latest version
- Selenium will automatically download compatible ChromeDriver
- If issue persists, manually download ChromeDriver and add to PATH

#### Issue 4: "Login failed" or "Username not found"
**Solution**:
- Verify user account exists on DemoQA
- Ensure username is exactly: `henna12`
- Ensure password is exactly: `Password@123`
- Try registering the user again manually

#### Issue 5: "Book not found in search results"
**Solution**:
- Verify internet connection is stable
- Check if DemoQA website is accessible
- Verify the book title spelling matches exactly
- Wait for page to fully load

#### Issue 6: "CSV file not created"
**Solution**:
- Check file permissions in project directory
- Verify write access to project root
- Check if file exists but in different location
- Look for IOException in console

#### Issue 7: "TimeoutException" or elements not found
**Solution**:
- Increase internet speed/connection stability
- Check if website structure has changed
- Verify element locators are still valid
- Increase wait timeout if needed

#### Issue 8: Maven dependency download fails
**Solution**:
- Check internet connection
- Verify Maven settings.xml configuration
- Try: `mvn clean install -U` (force update)
- Check firewall/proxy settings

---

### Debug Mode

To run with verbose logging:

```bash
# Maven with debug
mvn exec:java -Dexec.mainClass="Assignment" -X

# Java with debug
java -Dselenium.log.level=ALL -cp "..." Assignment
```

---

## Additional Information

### Environment Variables Reference

| Variable | Purpose | Example Value |
|----------|---------|---------------|
| `JAVA_HOME` | Java installation path | `C:\Program Files\Java\jdk-17` |
| `MAVEN_HOME` | Maven installation path | `C:\Program Files\Apache\maven` |
| `PATH` | System PATH | Includes `%JAVA_HOME%\bin` and `%MAVEN_HOME%\bin` |

### File Locations

| File | Location |
|------|----------|
| Test Script | `src/Assignment.java` |
| Configuration | `pom.xml` |
| Output CSV | `bookDetails.csv` (project root) |
| Compiled Classes | `target/classes/` |

---

## Support

For issues or questions:
1. Review this document thoroughly
2. Check troubleshooting section
3. Verify all prerequisites are met
4. Review test execution logs

---

**Document Status**: ✅ Complete  
**Last Verified**: 2024


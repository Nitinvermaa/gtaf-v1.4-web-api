# GTAF (Generic Test Automation Framework) v1.4.3 - Feature Documentation

## Framework Overview
GTAF is a comprehensive test automation framework supporting multiple platforms (Web, Mobile, API, Windows, Roku, STB) with extensive features for test execution, reporting, and management.

---

## Core Framework Features

### 1. **Multi-Platform Support**
- **Web Automation**
  - Selenium WebDriver support (Chrome, Firefox, Edge, Safari)
  - Playwright support (optional)
  - Headless execution
  - Browser profile management
  - Cookie management
  - Network proxy support (BrowserMobProxy)

- **Mobile Automation**
  - Android automation (Appium)
  - iOS automation (Appium)
  - Mobile browser testing
  - Device log capture
  - ADB commands support
  - Device connection utilities

- **API Testing**
  - REST API testing (RestAssured)
  - Request/Response logging
  - API console logs
  - Network log capture
  - Contract testing support (Pact)

- **Windows Application Testing**
  - Windows UI automation
  - Windows Calculator example support

- **Roku Testing**
  - Roku device automation
  - Roku-specific element types
  - Roku key handling

- **STB (Set-Top Box) Testing**
  - STB device automation
  - Prism tool support

### 2. **Test Execution Framework**

#### Execution Types
- **TestNG** - Primary test execution framework
- **JUnit 4 & 5** - Alternative execution frameworks
- **Cucumber** - BDD support with Gherkin syntax

#### Execution Modes
- Sequential execution
- Parallel execution
- Distributed execution (Selenium Grid)
- Cloud execution (BrowserStack, PCloudy, ScaleQA)

#### Test Management
- Test suite management
- Test case metadata via `@HeaderData` annotation
- Test retry mechanism
- Test filtering by suite, platform, feature
- Test prioritization

### 3. **Configuration Management**

#### Configuration Sources
- JSON configuration (`Configuration.json`)
- Properties files
- Environment variables
- Project-specific configurations
- Platform-specific configurations (Web, Android, iOS, API, Windows, Roku, STB)

#### Configuration Features
- Dynamic configuration loading
- Configuration validation
- Property model management
- Environment-specific settings

### 4. **Data-Driven Testing**

#### Data Sources
- **CSV** - CSV file reader
- **Excel** - Excel file reader (Apache POI)
- **JSON** - JSON data reader
- **XML** - XML data reader

#### Data Management
- Test data models
- Data container management
- Test data record handling
- Parameterized test execution

### 5. **Reporting & Logging**

#### Reporting Features
- **Extent Reports** - HTML reports with detailed test results
- **Email Reports** - Automated email reporting
- **Feature-wise breakdown** - Test results grouped by features
- **Execution summary** - High-level execution statistics
- **Environment details** - Execution environment information
- **Screenshot capture** - Automatic screenshot on failures
- **Video recording** - Test execution video recording (optional)

#### Logging Features
- Framework logger
- Log levels (Pass, Fail, Info, Debug)
- Driver-specific logging
- API request/response logging
- Network log capture
- Device log capture (mobile)

### 6. **UI Control & Element Management**

#### Web UI Controls
- `WebUiControl` - Web element wrapper
- Element location strategies (ID, XPath, CSS, Name, Tag, etc.)
- Wait mechanisms (implicit, explicit)
- Element interaction methods
- Screen Pattern support (Page Object Model)

#### Mobile UI Controls
- `MobileUiControl` - Mobile element wrapper
- Mobile-specific element types
- Touch actions support
- Swipe/scroll gestures
- Android/iOS specific extensions

#### Playwright Controls
- `PlaywrightUiControl` - Playwright element wrapper
- Playwright-specific element types

#### Windows Controls
- `WindowsUiControl` - Windows application element wrapper

### 7. **Driver Extensions & Utilities**

#### WebDriver Extensions
- `WebDriverExtension` - Enhanced WebDriver functionality
- Custom wait conditions
- JavaScript execution
- Browser management
- Window/tab management

#### Mobile Driver Extensions
- `AndroidDriverExtension` - Android-specific utilities
- `IOSDriverExtension` - iOS-specific utilities
- Scroll directions
- Device helper utilities
- ADB command factory

#### API Extensions
- `RestAPIExtension` - REST API utilities
- Request builders
- Response validators
- JSON/XML parsing

### 8. **Screen Pattern & Page Object Model**

#### Screen Pattern Support
- `ScreenPattern` - Base class for page objects
- UI control factory methods
- Element initialization
- Screen factory pattern

#### Page Object Features
- Reusable page objects
- Screen/page initialization
- Element encapsulation
- Action methods

### 9. **Verification & Assertions**

#### Verification Framework
- `Verify` class - Assertion utilities
- `VerificationFailException` - Custom exception handling
- Multiple assertion types:
  - Equals verification
  - Contains verification
  - True/False verification
  - Not null verification

#### BDD-Style Assertions
- GIVEN/WHEN/THEN/AND annotations
- Step-by-step verification
- Readable test steps

### 10. **Grid & Cloud Support**

#### Selenium Grid
- Hub management
- Node configuration
- Grid server utilities
- Local/remote grid support

#### Cloud Platforms
- **BrowserStack** - BrowserStack integration
- **PCloudy** - PCloudy device cloud
- **ScaleQA** - ScaleQA cloud platform
- Cloud device management
- Cloud-specific configurations

### 11. **Network & Proxy Support**

#### Network Features
- BrowserMobProxy integration
- Network log capture
- HTTP request/response interception
- Network performance monitoring

### 12. **Video Recording**

#### Video Features
- Test execution video recording
- FFmpeg integration
- Video utilities
- Specialized screen recorder
- Mobile video recording

### 13. **Email Integration**

#### Email Features
- Gmail API integration
- Automated report emailing
- Customizable email templates
- Email configuration (To, CC, BCC)
- Email attachments support

### 14. **Database Support**

#### Database Features
- MySQL connector
- Database updater utilities
- Test result storage (optional)
- SQLite support

### 15. **Test Suite Management**

#### Suite Features
- Test suite generation
- Suite updater utilities
- Excel-based suite management
- JSON-based suite configuration
- Local suite generation

### 16. **Utility Classes**

#### File Utilities
- `FileUtil` - File operations
- File reading/writing
- Directory management
- Resource file handling

#### Date/Time Utilities
- `DateTimeUtil` - Date and time operations
- Timestamp generation
- Date formatting

#### Random Utilities
- `RandomUtils` - Random data generation
- Random string/number generation
- Test data randomization

#### Image Utilities
- `ImageUtils` - Image processing
- Screenshot utilities
- Image comparison

#### Process Utilities
- `ProcessUtil` - Process management
- Command execution
- Process monitoring

#### SSH Utilities
- `SSHHelper` - SSH connection support
- Remote command execution

#### Network Utilities
- `NetworkLogCaptureHelper` - Network log utilities
- Network monitoring

### 17. **BDD Support (Cucumber)**

#### BDD Features
- Gherkin syntax support
- Step definitions
- Scenario management
- Feature file parsing
- Cucumber executor

### 18. **Jenkins Integration**

#### CI/CD Features
- Jenkins pipeline support
- Jenkins node service
- Jenkins configuration

### 19. **Report Portal Integration**

#### Reporting Features
- ReportPortal agent integration
- Test result reporting to ReportPortal
- Advanced reporting capabilities

### 20. **Test Listeners & Hooks**

#### Listener Support
- TestNG listeners
- JUnit listeners
- Cucumber listeners
- Custom test listeners
- Retry analyzer

### 21. **Capability Management**

#### Capability Features
- `CapabilityManager` - Capability configuration
- Browser capabilities
- Mobile capabilities
- Cloud capabilities
- Dynamic capability setting

### 22. **Initialization & Setup**

#### Initialization Features
- `InitializerScript` - Base initialization class
- Platform-specific initialization
- Driver initialization
- Configuration loading
- Screen/page initialization

### 23. **Model Classes**

#### Data Models
- Test case models
- Execution models
- Configuration models
- Device models
- User models
- Report models
- Result models

### 24. **Enums & Constants**

#### Enum Support
- Platform enums (WEB, ANDROID, IOS, API, WINDOWS, ROKU, STB)
- Suite enums (REGRESSION, SMOKE, P1, P2, etc.)
- Browser enums
- Element type enums
- Execution mode enums
- Log type enums

### 25. **Exception Handling**

#### Exception Classes
- `VerificationFailException` - Verification failures
- `DriverNotCreated` - Driver creation errors
- `ServerNotStarted` - Server startup errors
- `NoTestFoundForExecution` - Test discovery errors
- `DeviceNotFoundException` - Device connection errors

### 26. **Scheduler & Execution Management**

#### Scheduling Features
- Test execution scheduler
- Job scheduling
- Execution container management
- Result container management

### 27. **Contract Testing**

#### Contract Features
- Pact integration
- Contract driver
- Contract logger
- API contract validation

### 28. **Device Management**

#### Device Features
- Device connection utilities
- Device status monitoring
- Device acquisition
- Device configuration
- ADB command execution

### 29. **Test Data Management**

#### Data Features
- Test data reader interfaces
- Multiple data source support
- Data validation
- Data transformation

### 30. **Configuration Parsers**

#### Parser Support
- Viavi parser
- Cucumber parser
- Configuration parsers
- Test suite parsers

---

## Framework Architecture

### Package Structure
```
com.gl.testngfw
├── api/                    # API extensions and UI controls
├── common/                 # Common utilities and helpers
├── configurations/        # Configuration classes
├── datadriven/            # Data-driven testing support
├── email/                 # Email integration
├── enums/                 # Enumeration classes
├── execution/             # Test execution framework
├── gherkin/               # BDD/Gherkin support
├── logging/               # Logging framework
├── modles/                # Data models
├── setup/                 # Setup and initialization
└── utility/               # Utility classes
```

### Key Classes

#### Core Classes
- `InitializerScript` - Base class for test scripts
- `Executor` - Test execution engine
- `CapabilityManager` - Capability management
- `FrameworkLogger` - Logging framework
- `Verify` - Assertion utilities

#### Extension Classes
- `WebDriverExtension` - Web driver extensions
- `AndroidDriverExtension` - Android extensions
- `IOSDriverExtension` - iOS extensions
- `RestAPIExtension` - API extensions

#### Control Classes
- `WebUiControl` - Web UI control
- `MobileUiControl` - Mobile UI control
- `PlaywrightUiControl` - Playwright control
- `WindowsUiControl` - Windows control

#### Pattern Classes
- `ScreenPattern` - Page Object base class
- `ScreenFactory` - Screen factory pattern

---

## Dependencies

### Core Dependencies
- Selenium WebDriver 4.13.0
- Appium Java Client 8.5.1
- TestNG 7.8.0
- JUnit 4.13.2 & 5.9.2
- Cucumber 6.11.0
- RestAssured 5.3.0
- Playwright 1.46.0
- ExtentReports 5.1.0
- Apache POI 5.2.2
- Jackson 2.15.2
- Log4j 2.19.0

### Cloud & Integration
- BrowserStack Local Java
- PCloudy Java Connector
- ReportPortal Agent
- Gmail API
- WireMock 3.0.0

---

## Usage Patterns

### Web Test Example
```java
@HeaderData(
    testCaseUniqueId = "WEB_01",
    featureName = "Login",
    executableFor = {Platforms.WEB},
    suite = {Suites.REGRESSION}
)
@Test
public void testLogin() throws VerificationFailException {
    GIVEN("User is on login page");
    getWebDriver().get(baseURL);
    WHEN("User enters credentials");
    loginPage.enterUsername("user");
    loginPage.enterPassword("pass");
    THEN("User is logged in");
    Verify.verifyTrue(loginPage.isLoggedIn());
}
```

### API Test Example
```java
@HeaderData(
    testCaseUniqueId = "API_01",
    featureName = "Users",
    executableFor = {Platforms.API},
    suite = {Suites.REGRESSION}
)
@Test
public void testGetUsers() throws VerificationFailException {
    GIVEN("API endpoint is available");
    WHEN("GET request is sent");
    ValidatableResponse response = getApiDriver().getRequest(BASE_URL + "/users");
    THEN("Response status is 200");
    Verify.verifyEquals(response.extract().statusCode(), 200);
}
```

### Mobile Test Example
```java
@HeaderData(
    testCaseUniqueId = "MOBILE_01",
    featureName = "Calculator",
    executableFor = {Platforms.ANDROID},
    suite = {Suites.REGRESSION}
)
@Test
public void testAddition() throws VerificationFailException {
    GIVEN("Calculator app is open");
    WHEN("User adds two numbers");
    calculatorScreen.enterNumber("23");
    calculatorScreen.clickAdd();
    calculatorScreen.enterNumber("17");
    THEN("Result is correct");
    Verify.verifyEquals(calculatorScreen.getResult(), "40");
}
```

---

## Configuration Example

### Configuration.json Structure
```json
{
  "framework": {
    "executionType": "WEB,API",
    "executionMode": "parallel",
    "retryFailedTestCount": "0"
  },
  "web": {
    "browserList": "Chrome",
    "headless": "false"
  },
  "projectConfig": {
    "BaseURL": "https://example.com"
  }
}
```

---

## Notes

### Unnecessary Code (May Not Be Needed)
- Roku-specific code (if not using Roku)
- STB-specific code (if not using STB)
- Viavi parser (if not using Viavi)
- Contract testing (if not using Pact)
- ReportPortal integration (if not using ReportPortal)
- Database updater (if not using database)
- Some cloud platform integrations (if not using those platforms)

### Core Components (Essential)
- API extensions
- WebDriver extensions
- Mobile extensions
- Screen Pattern
- UI Controls
- Verification framework
- Logging framework
- Configuration management
- Test execution framework
- Reporting (ExtentReports)
- Email integration
- Utility classes

---

## Framework Version
**GTAF v1.4.3**

## Java Version
**Java 17**

## Build Tool
**Maven**

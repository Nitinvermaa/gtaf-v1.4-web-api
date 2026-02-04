# GTAF Framework - Extracted Code Structure

## Extracted JAR Location
`repo/com/gl/gtaf/GTAF/1.4.3/GTAF-1.4.3.jar`

## Extraction Location
`extracted_jar/`

---

## Complete Package Structure

### 1. API Package (`com.gl.testngfw.api`)
**Purpose**: API extensions and UI control classes

**Classes**:
- `AdbCommandsFactory.class` - ADB command factory
- `AndroidDriverExtension.class` - Android driver extensions
- `AndroidDriverExtension$ScrollDirection.class` - Scroll direction enum
- `BrowserProxyHelper.class` - Browser proxy utilities
- `ConsumerClient.class` - Consumer client
- `Container.class` - Container class
- `DeviceHelper.class` - Device helper utilities
- `DeviceHelper$DeviceNotFoundException.class` - Device exception
- `IOSDriverExtension.class` - iOS driver extensions
- `IOSDriverExtension$ScrollDirection.class` - Scroll direction enum
- `MobileUiControl.class` - Mobile UI control wrapper
- `PlaywrightUiControl.class` - Playwright UI control
- `RestAPIExtension.class` - REST API extension utilities
- `ScreenPattern.class` - Base class for Page Object Model
- `ScreenPattern$1.class` - Inner class
- `UiControl.class` - Base UI control interface
- `UiControl$1.class` - Inner class
- `WebDriverExtension.class` - WebDriver extension utilities
- `WebDriverExtension$1.class` - Inner class
- `WebUiControl.class` - Web UI control wrapper
- `WindowsUiControl.class` - Windows UI control

**Usage**: Core UI interaction and driver extension classes

---

### 2. Common Package (`com.gl.testngfw.common`)
**Purpose**: Common utilities and helper classes

**Classes**:
- `Constants.class` - Framework constants
- `CucumberParser.class` - Cucumber feature parser
- `DBUpdater.class` - Database updater
- `DBUpdater$1.class` - Inner class
- `ExtentReportHelper.class` - ExtentReports helper
- `ExtentReportHelper$ExtendResult.class` - Result model
- `ExtentReportHelper1.class` - Alternative ExtentReports helper
- `ExtentReportHelper1$ExtendResult.class` - Result model
- `GenerateLocalExecutionSuite.class` - Local suite generator
- `PackageUtil.class` - Package utilities
- `TestSuiteUpdater.class` - Test suite updater
- `ViaviParser.class` - Viavi parser

**Usage**: Common utilities for reporting, parsing, and suite management

---

### 3. Configurations Package (`com.gl.testngfw.configurations`)
**Purpose**: Configuration management classes

**Classes** (16 files):
- `AndroidConfig.class` - Android configuration
- `ApiConfig.class` - API configuration
- `BrowserStackConfig.class` - BrowserStack configuration
- `Configurations.class` - Main configuration class
- `EmailConfig.class` - Email configuration
- `FrameworkConfig.class` - Framework configuration
- `IosConfig.class` - iOS configuration
- `PCloudyConfig.class` - PCloudy configuration
- `PlayWrightConfig.class` - Playwright configuration
- `ProjectConfig.class` - Project configuration
- `Properties.class` - Properties handler
- `RokuConfig.class` - Roku configuration
- `STBConfig.class` - STB configuration
- `ViaviConfig.class` - Viavi configuration
- `WebConfig.class` - Web configuration
- `WindowsConfig.class` - Windows configuration

**Usage**: Platform and feature-specific configuration management

---

### 4. Data-Driven Package (`com.gl.testngfw.datadriven`)
**Purpose**: Data-driven testing support

#### Model Subpackage (`model/`)
- `DataContainer.class` - Data container
- `TestDataRecord.class` - Test data record model
- `Values.class` - Values model

#### Reader Subpackage (`reader/`)
- `CSVDataReader.class` - CSV data reader
- `ExcelDataReader.class` - Excel data reader
- `JSONDataReader.class` - JSON data reader
- `TestDataReader.class` - Base test data reader interface
- `XMLDataReader.class` - XML data reader

#### XML Subpackage (`reader/xml/`)
- `Element.class` - XML element model
- `Record.class` - XML record model
- `TestData.class` - XML test data model

**Usage**: Reading test data from various sources (CSV, Excel, JSON, XML)

---

### 5. Email Package (`com.gl.testngfw.email`)
**Purpose**: Email integration

**Classes**:
- `MailSender.class` - Email sender
- `SendEmail.class` - Email sending utility

**Usage**: Sending test reports via email

---

### 6. Enums Package (`com.gl.testngfw.enums`)
**Purpose**: Enumeration classes

**Classes** (25 files):
- `AndroidSendKey.class` - Android send key enum
- `Authority.class` - Authority enum
- `Browser.class` - Browser enum
- `ConfigProperty.class` - Configuration property enum
- `DataType.class` - Data type enum
- `DeviceStatus.class` - Device status enum
- `ElementType.class` - Element type enum
- `ExecutionMode.class` - Execution mode enum
- `ExecutorType.class` - Executor type enum (TESTNG, JUNIT, CUCUMBER)
- `HideKeyBoard.class` - Hide keyboard enum
- `IOSSendKeys.class` - iOS send keys enum
- `LogType.class` - Log type enum
- `MobileElementType.class` - Mobile element type enum
- `MosType.class` - MOS type enum
- `OEM.class` - OEM enum
- `Platforms.class` - Platform enum (WEB, ANDROID, IOS, API, WINDOWS, ROKU, STB)
- `PlaywrightElementType.class` - Playwright element type enum
- `RokuElementType.class` - Roku element type enum
- `RokuKeys.class` - Roku keys enum
- `RokuStatus.class` - Roku status enum
- `SeleniumElementType.class` - Selenium element type enum
- `SuiteHeader.class` - Suite header enum
- `SuiteHeaders.class` - Suite headers enum
- `Suites.class` - Suite enum (REGRESSION, SMOKE, P1, P2, etc.)
- `WindowsElementType.class` - Windows element type enum

**Usage**: Type-safe constants for framework operations

---

### 7. Execution Package (`com.gl.testngfw.execution`)
**Purpose**: Test execution framework

**Classes** (15 files):
- `CucumberListener.class` - Cucumber test listener
- `Executor.class` - Main test executor
- `Executor$1.class` - Inner class
- `HeaderData.class` - Test metadata annotation
- `JunitListener.class` - JUnit test listener
- `JunitRunner.class` - JUnit test runner
- `MyTestExecutor.class` - Custom test executor
- `MyTestExecutor$1.class` - Inner class
- `MyTransformer.class` - Test transformer
- `RetryAnalyzer.class` - Test retry analyzer
- `TestExecutor.class` - Base test executor
- `TestListener.class` - TestNG test listener
- `TestNgRunner.class` - TestNG test runner
- `TestNgRunner$1.class` - Inner class
- `ViaviExecutor.class` - Viavi executor

**Usage**: Test execution, listeners, and runners

---

### 8. Gherkin Package (`com.gl.testngfw.gherkin`)
**Purpose**: BDD/Gherkin support

**Classes**:
- `And.class` - AND step annotation
- `BDD.class` - BDD annotation
- `GherkinSteps.class` - Gherkin steps handler
- `Given.class` - GIVEN step annotation
- `Scenario.class` - Scenario annotation
- `Then.class` - THEN step annotation
- `When.class` - WHEN step annotation

**Usage**: BDD-style test annotations

---

### 9. Logging Package (`com.gl.testngfw.logging`)
**Purpose**: Logging framework

**Classes** (11 files):
- `DriverNotCreated.class` - Driver creation exception
- `FailLevel.class` - Fail log level
- `FrameworkLogger.class` - Main framework logger
- `FrameworkLogger$1.class` - Inner class
- `LogClient.class` - Log client
- `LoggerUtil.class` - Logger utilities
- `NoTestFoundForExecution.class` - No test found exception
- `PassLevel.class` - Pass log level
- `ServerNotStarted.class` - Server startup exception
- `VerificationFailException.class` - Verification failure exception
- `Verify.class` - Verification/assertion utilities

**Usage**: Logging and verification framework

---

### 10. Models Package (`com.gl.testngfw.modles`)
**Purpose**: Data models

**Classes** (41 files):
- `AcquireDevices.class` - Device acquisition model
- `Browser.class` - Browser model
- `ConfigData.class` - Configuration data model
- `ConfigData$1.class` - Inner class
- `Device.class` - Device model
- `Execution.class` - Execution model
- `ExecutionSelectedParams.class` - Execution parameters model
- `ExecutionStatus.class` - Execution status model
- `ExecutorService.class` - Executor service model
- `FeatureJson.class` - Feature JSON model
- `GridNode.class` - Grid node model
- `HubDetails.class` - Hub details model
- `Log.class` - Log model
- `LoginResponse.class` - Login response model
- `MobileNetwork.class` - Mobile network model
- `Node.class` - Node model
- `Parameters.class` - Parameters model
- `PlatformJson.class` - Platform JSON model
- `Project.class` - Project model
- `Property.class` - Property model
- `PropertyModel.class` - Property model wrapper
- `Report.class` - Report model
- `Reports.class` - Reports collection model
- `Result.class` - Result model
- `ResultData.class` - Result data model
- `ResultResponseJson.class` - Result response JSON model
- `RokuMediaPlayerInfo.class` - Roku media player model
- `ScheduleJob.class` - Schedule job model
- `Screenshot.class` - Screenshot model
- `Steps.class` - Test steps model
- `SupportedPlatforms.class` - Supported platforms model
- `Test.class` - Test model
- `TestCase.class` - Test case model
- `TestContext.class` - Test context model
- `TestParameters.class` - Test parameters model
- `TestSuite.class` - Test suite model
- `UpdateExecution.class` - Update execution model
- `User.class` - User model
- `UserDevice.class` - User device model
- `UserRole.class` - User role model
- `Video.class` - Video model

**Usage**: Data transfer objects and models

---

### 11. Setup Package (`com.gl.testngfw.setup`)
**Purpose**: Setup and initialization

**Main Classes**:
- `AppiumManager.class` - Appium server manager
- `AppiumManager$1.class` - Inner class
- `BaseInitializer.class` - Base initializer
- `BaseInitializer$1.class` - Inner class
- `BrowserStack.class` - BrowserStack integration
- `BrowserStack$1.class` - Inner class
- `BrowserStack$DeviceDTO.class` - Device DTO
- `CapabilityManager.class` - Capability manager
- `CucumberExecutor.class` - Cucumber executor
- `ExecutionContainer.class` - Execution container
- `GridInitializer.class` - Grid initializer
- `InitializerScript.class` - Base initializer script
- `JunitConfig.class` - JUnit configuration
- `JunitInitializer.class` - JUnit initializer
- `JunitInitializer$1.class` - Inner class
- `Pcloudy.class` - PCloudy integration
- `ResultContainer.class` - Result container
- `Scheduler.class` - Test scheduler

#### Platforms Subpackage (`platforms/`)

##### API Subpackage (`platforms/api/`)
- `APIDriver.class` - API driver
- `APILogger.class` - API logger

##### Contract Subpackage (`platforms/contract/`)
- `ContractDriver.class` - Contract driver
- `ContractLogger.class` - Contract logger

##### Grid Subpackage (`platforms/grid/`)
- `GridServer.class` - Grid server
- `Hub.class` - Selenium Hub
- `HubUtil.class` - Hub utilities
- `NodeConfig.class` - Node configuration
- `NodeUtil.class` - Node utilities

##### Interfaces Subpackage (`platforms/interfaces/`)
- `DriverManager.class` - Driver manager interface
- `LogManager.class` - Log manager interface
- `PlatformInitializer.class` - Platform initializer interface
- `ServerInitializer.class` - Server initializer interface
- `VideoManager.class` - Video manager interface

##### Mobile Subpackage (`platforms/mobile/`)
- `MobileDriver.class` - Mobile driver
- `MobileLogger.class` - Mobile logger
- `MobileServer.class` - Mobile server
- `MobileVideo.class` - Mobile video recorder

##### Playwright Subpackage (`platforms/playwright/`)
- `PlaywrightDriver.class` - Playwright driver
- `PlaywrightLogger.class` - Playwright logger

##### Web Subpackage (`platforms/web/`)
- `EventListener.class` - Web event listener
- `WebDriver.class` - Web driver wrapper
- `WebDriver$1.class` - Inner class
- `WebLogger.class` - Web logger
- `WebServer.class` - Web server
- `WebServer$1.class` - Inner class
- `WebVideo.class` - Web video recorder

##### Windows Subpackage (`platforms/windows/`)
- Windows-specific classes (4 files)

##### Manager Classes
- `PlatformManager.class` - Platform manager
- `PlatformManager$1.class` - Inner class
- `ServerManager.class` - Server manager
- `ServerManager$1.class` - Inner class

**Usage**: Platform initialization, driver management, and server setup

---

### 12. Utility Package (`com.gl.testngfw.utility`)
**Purpose**: Utility classes

**Classes** (23 files):
- `Checksum.class` - Checksum utilities
- `CleanupResources.class` - Resource cleanup
- `CommandLineExecutor.class` - Command line execution
- `CommandOutputStream.class` - Command output stream
- `ConsumerClient.class` - Consumer client utility
- `DateTimeUtil.class` - Date/time utilities
- `DeviceConnectionUtil.class` - Device connection utilities
- `ExcelSuiteHelper.class` - Excel suite helper
- `ExcelUtil.class` - Excel utilities
- `FileUtil.class` - File utilities
- `ImageUtils.class` - Image utilities
- `NetworkLogCaptureHelper.class` - Network log capture
- `ProcessUtil.class` - Process utilities
- `RandomUtils.class` - Random data utilities
- `RandomUtils$Mode.class` - Random mode enum
- `SpecializedScreenRecorder.class` - Screen recorder
- `SSHHelper.class` - SSH utilities
- `TestFailureProviderRule.class` - Test failure provider
- `Util.class` - General utilities
- `Util$1.class` - Inner class
- `Util$2.class` - Inner class
- `VideoRecord.class` - Video recording
- `VideoUtil.class` - Video utilities

**Usage**: Common utility functions

---

## META-INF Directory

### MANIFEST.MF
- JAR manifest file

### Maven Metadata
- `com.gl.gtaf/GTAF/` - Maven metadata files

---

## Resource Files

- `NoImage.png` - Default image resource
- `reportportal.properties` - ReportPortal configuration

---

## Summary

### Total Classes: ~250+ classes

### Core Packages:
1. **api/** - UI controls and driver extensions (18 classes)
2. **common/** - Common utilities (12 classes)
3. **configurations/** - Configuration management (16 classes)
4. **datadriven/** - Data-driven testing (11 classes)
5. **email/** - Email integration (2 classes)
6. **enums/** - Enumeration classes (25 classes)
7. **execution/** - Test execution (15 classes)
8. **gherkin/** - BDD support (7 classes)
9. **logging/** - Logging framework (11 classes)
10. **modles/** - Data models (41 classes)
11. **setup/** - Setup and initialization (53+ classes)
12. **utility/** - Utility classes (23 classes)

---

## Essential Components for New Framework

### Must Have:
1. `api/` package - UI controls and extensions
2. `logging/` package - Logging and verification
3. `setup/InitializerScript.class` - Base test class
4. `execution/Executor.class` - Test executor
5. `execution/HeaderData.class` - Test annotation
6. `configurations/` package - Configuration management
7. `utility/` package - Utility classes
8. `common/ExtentReportHelper.class` - Reporting

### Optional (Platform-Specific):
- Mobile extensions (if using mobile)
- API extensions (if using API testing)
- Playwright (if using Playwright)
- Windows (if using Windows apps)

### Can Remove (If Not Needed):
- Roku-specific code
- STB-specific code
- Viavi parser
- Contract testing
- ReportPortal (if not using)
- Database updater (if not using database)
- Some cloud platform integrations

---

## Next Steps

1. **Decompile Classes**: Use a Java decompiler (e.g., JD-GUI, CFR, Procyon) to convert `.class` files to `.java` source files
2. **Organize Source**: Create a proper Maven project structure with source code
3. **Remove Unnecessary Code**: Remove platform-specific code not needed for your framework
4. **Update Dependencies**: Ensure all dependencies are properly configured
5. **Test Integration**: Integrate with your new framework and test

---

## Decompilation Tools

Recommended tools for decompiling `.class` files:
1. **JD-GUI** - GUI-based decompiler
2. **CFR** - Command-line decompiler
3. **Procyon** - Java decompiler
4. **Fernflower** - IntelliJ IDEA decompiler

Command example (using CFR):
```bash
java -jar cfr.jar extracted_jar/com/gl/testngfw/api/*.class --outputdir src/main/java/com/gl/testngfw/api/
```

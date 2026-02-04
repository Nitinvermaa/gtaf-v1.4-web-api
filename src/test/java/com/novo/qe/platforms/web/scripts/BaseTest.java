package com.novo.qe.platforms.web.scripts;

import com.gl.testngfw.api.WebDriverExtension;
import com.gl.testngfw.setup.CapabilityManager;
import com.novo.qe.common.BaseTestScript;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import java.util.HashMap;
import java.util.Map;

public class BaseTest extends BaseTestScript {

    protected void navToGloballogicPage() {
        getWebDriver().get(projectConfig.get("BaseURL").getValue());
    }

    protected void updateConfiguration(){
        String userDataDir2 = "C:\\NOVO_POC\\gtaf-v1.4-web-api\\Profile";
        String profileName = "Profile 1";

        ChromeOptions options = new ChromeOptions();
        options.addArguments("user-data-dir=" + userDataDir2);
        options.addArguments("profile-directory=" + profileName);
        CapabilityManager.setChromeOptions(options);
    }


//    protected void updateConfiguration(){
////        String userProfilePath = "C:\\Users\\mohak.r.barokar\\AppData\\Local\\Google\\Chrome\\User Data\\Profile 1";
//        String userDataDir2 = "C:\\NOVO_POC\\gtaf-v1.4-web-api\\Profile";
//        String userDataDir = "C:/Users/mohak.r.barokar/AppData/Local/Google/Chrome/User Data"; // Change to your Chrome user data directory
//        String profileName = "Default"; // Replace with the name of the profile you want to use
//
////        Map<String, String> arguments = new HashMap<>();
////        arguments.put("user-data-dir", userProfilePath); // Replace with your userProfilePath
////        arguments.put("profile-directory", "Default");
////        ChromeOptions options = new ChromeOptions();
//
//        // Add arguments to ChromeOptions
////        for (Map.Entry<String, String> entry : arguments.entrySet()) {
////            options.addArguments(entry.getKey() + "=" + entry.getValue());
////        }
//
//        // Convert ChromeOptions into DesiredCapabilities
//        //C:\Users\mohak.r.barokar\AppData\Local\Google\Chrome\User Data\Profile 1
////        DesiredCapabilities capabilities = new DesiredCapabilities();
//////        options.addArguments("user-data-dir=" + userDataDir);
//////        options.addArguments("profile-directory=" + profileName);
////        capabilities.setCapability("user-data-dir=",userDataDir);
////        capabilities.setCapability("profile-directory=",profileName);
//        DesiredCapabilities capabilities = new DesiredCapabilities();
//        capabilities.setCapability("goog:chromeOptions", new org.openqa.selenium.chrome.ChromeOptions()
//                .addArguments("user-data-dir=" + userDataDir2)
//                .addArguments("profile-directory=" + profileName)
//        );
//
//        // Set the capabilities using the provided method
//        CapabilityManager.setChromeCapabilities(capabilities);
////        options.addArguments("user-data-dir=" + userProfilePath); // Specify the user data directory
////        options.addArguments("profile-directory=Default");
//
//    }
    protected void navToNovoPage() {
//        String userProfilePath = "C:\\Users\\mohak.r.barokar\\AppData\\Local\\Google\\Chrome\\User Data";
//        ChromeOptions options = new ChromeOptions();
//        options.addArguments("user-data-dir=" + userProfilePath); // Specify the user data directory
//        options.addArguments("profile-directory=Default"); // Specify the profile directory (Default or Profile n)

        // Initialize the WebDriver with ChromeOptions
//        WebDriver driver = new ChromeDriver(options);

        getWebDriver().get(projectConfig.get("BaseURL").getValue());
//        Cookie loginCookie = new Cookie("login-token", "login%3aeyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiJtb2hhay5yLmJhcm9rYXJAZ2xvYmFsbG9naWMuY29tIiwiZXhwIjoxNzM2NDY3NTI3LCJpYXQiOjE3MzY0MjQzMjcsInNjb3BlIjoibG9naW4ifQ.qoVoGOoUPaCGnNytXZrgP10AHZilPs3FiuUXYkPWhIw%3acrx.default");
//        Cookie affinityCookie = new Cookie("affinity", "\"e3ca682d525832ec\"");
//        Cookie sidCookie = new Cookie("apt.sid", "AP-AULLRFDZLJ9K-2-1736422690662-93952914");
//        Cookie uidCookie = new Cookie("apt.uid", "AP-AULLRFDZLJ9K-2-1736422690663-17819353.0.2.744fde70-04ec-47fc-9dce-297dce3f40d8");
//        Cookie clusterCookie = new Cookie("kndctr_8F99160E571FC0427F000101_AdobeOrg_cluster", "ind1");
//        Cookie identityCookie = new Cookie("kndctr_8F99160E571FC0427F000101_AdobeOrg_identity", "CiYzNzgxNDkxMzk1NzU5MzkxNTI0MzI2ODI0MDI2OTgxNjI4NjkxOVITCOyG4dbEMhABGAEqBElORDEwAPAB7Ibh1sQy");
//        Cookie loginCookie = new Cookie.Builder("login-token", "login%3aeyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiJtb2hhay5yLmJhcm9rYXJAZ2xvYmFsbG9naWMuY29tIiwiZXhwIjoxNzM2NDY3NTI3LCJpYXQiOjE3MzY0MjQzMjcsInNjb3BlIjoibG9naW4ifQ.qoVoGOoUPaCGnNytXZrgP10AHZilPs3FiuUXYkPWhIw%3acrx.default")
//                .domain("author-p115973-e1140754.adobeaemcloud.com")  // Set the domain
//                .path("/")  // Path
//                .isSecure(true)  // Secure cookie
//                .isHttpOnly(true)  // HttpOnly cookie
//                .build();
//        getWebDriver().manage().addCookie(loginCookie);
//        getWebDriver().manage().addCookie(affinityCookie);
//        getWebDriver().manage().addCookie(sidCookie);
//        getWebDriver().manage().addCookie(uidCookie);
//        getWebDriver().manage().addCookie(clusterCookie);
//        getWebDriver().manage().addCookie(identityCookie);
//        Thread.sleep(1000);
//        getWebDriver().navigate().refresh();

    }
}

package com.novo.qe.platforms.web.scripts;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.time.Duration;

public class TestClass {
    public static void main(String[] args) throws InterruptedException, IOException {
        System.setProperty("webdriver.chrome.driver", "C:\\POC\\chromedriver.exe");
//        WebDriverManager.chromedriver().setup();
        // Specify the path to the Chrome user data directory
        String projectRoot = System.getProperty("user.dir");
        System.out.println("Project root path: " + projectRoot);
        String userDataDir2 = projectRoot + "/Profile";
//        String userDataDir2 = "C:\\NOVO_POC\\gtaf-v1.4-web-api\\Profile";
        String userDataDir = "C:/Users/mohak.r.barokar/AppData/Local/Google/Chrome/User Data"; // Change to your Chrome user data directory
        String profileName = "Profile 1"; // Replace with the name of the profile you want to use

//         Create ChromeOptions to configure browser settings
        ChromeOptions options = new ChromeOptions();
//        options.addArguments("user-data-dir=" + userDataDir2);
//        options.addArguments("profile-directory=" + profileName);

//         Launch Chrome browser with the specified profile
        WebDriver driver = new ChromeDriver(options);


        //Capa
//        DesiredCapabilities capabilities = new DesiredCapabilities();
//        capabilities.setCapability("user-data-dir",userDataDir);
//        capabilities.setCapability("profile-directory",profileName);
//        capabilities.setCapability("goog:chromeOptions", new org.openqa.selenium.chrome.ChromeOptions()
//                .addArguments("user-data-dir=" + userDataDir)
//                .addArguments("profile-directory=" + profileName)
//        );

        // Create ChromeDriver instance with DesiredCapabilities
//        WebDriver driver = new RemoteWebDriver(capabilities);
//        WebDriver driver = new ChromeDriver(capabilities);
//        WebDriver driver = new ChromeDriver(capabilities);

        // Open a website to test
//        driver.get("https://author-p115973-e1140754.adobeaemcloud.com");
//        Thread.sleep(10000);
//        driver.findElement(By.id("submit-button-ims")).click();
//        Thread.sleep(10000);
        //feedback-button

        driver.get("http://www.google.com");
//        WebElement ele = driver.findElement(By.id("hplogo"));
//        WebElement element = driver.findElement(By.id("submit-button-ims"));
        WebElement element = driver.findElement(By.xpath("//img[@alt='Google']"));

        // Take a full-page screenshot
        File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        // Read the full-page screenshot as a BufferedImage
        BufferedImage fullImg = ImageIO.read(screenshot);

        // Get the location and size of the element
        Rectangle rect = element.getRect();
        int elementWidth = rect.getWidth();
        int elementHeight = rect.getHeight();
        int elementX = rect.getX();
        int elementY = rect.getY();

        // Crop the full screenshot to the element's size
        BufferedImage elementScreenshot = fullImg.getSubimage(elementX, elementY, elementWidth, elementHeight);

        // Save the cropped image to a file
        ImageIO.write(elementScreenshot, "png", new File("element_screenshot.png"));

        System.out.println("Screenshot of specific area saved successfully.");




        // Define the locator for the Feedback button
//        By feedbackButtonLocator = By.id("feedback-button"); // Replace with the actual locator
//
//        // Create a WebDriverWait instance
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//
//        // Wait until the Feedback button is visible
//        WebElement feedbackButton = wait.until(ExpectedConditions.visibilityOfElementLocated(feedbackButtonLocator));
//
//        // Interact with the Feedback button
//        System.out.println("Feedback button is visible. Clicking it...");
//
//        driver.navigate().to("https://author-p115973-e1140754.adobeaemcloud.com/ui#/aem/sites.html/content/nni/us/en");
//
//        // Perform your automation steps
//        wait.until(ExpectedConditions.visibilityOfElementLocated(feedbackButtonLocator));
//        // Close the browser
        driver.quit();

    }
}

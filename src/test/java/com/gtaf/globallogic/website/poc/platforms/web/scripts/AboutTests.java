package com.gtaf.globallogic.website.poc.platforms.web.scripts;

import com.gl.testngfw.enums.Platforms;
import com.gl.testngfw.enums.Suites;
import com.gl.testngfw.execution.HeaderData;
import com.gl.testngfw.logging.VerificationFailException;
import org.testng.annotations.Test;

public class AboutTests extends BaseTest {
    @HeaderData(
            testCaseUniqueId = "AboutDetails_03",
            featureName = "About-Company",
            executableFor = {Platforms.WEB},
            testDescription = "Verify that the user can access the About page and validate the About details ",
            testCaseId = "AboutDetails_03",
            requirementID = "Req_ver_0.0.2_ID-3.0.0",
            suite = {Suites.REGRESSION, Suites.P1}
    )
    @Test(priority = 1)
    public void verifyAboutData() throws VerificationFailException, InterruptedException {
        GIVEN("User is on Globallogic.com website.");
        navToGloballogicPage();
        browseDigitalProductPage.handlePopup();
        WHEN("When navigate to the About page");
        browseAboutPage.browserCompanyFacts();
        THEN("About details are displayed.");
        browseAboutPage.verifyAboutDetails();
    }
}


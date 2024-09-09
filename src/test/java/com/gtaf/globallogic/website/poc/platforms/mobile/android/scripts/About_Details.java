package com.gtaf.globallogic.website.poc.platforms.mobile.android.scripts;

import com.gl.testngfw.enums.Platforms;
import com.gl.testngfw.enums.Suites;
import com.gl.testngfw.execution.HeaderData;
import com.gl.testngfw.logging.VerificationFailException;
import com.gtaf.globallogic.website.poc.platforms.mobile.android.screens.About_Screen;
import org.testng.annotations.Test;

public class About_Details extends BaseTestMobile{
    @HeaderData(
            testCaseUniqueId = "AboutDetails_01",
            featureName = "About-Company",
            executableFor = {Platforms.ANDROID_CHROME, Platforms.IOS},
            testDescription = "Verify that the user can access the About page and validate the company facts ",
            testCaseId = "AboutDetails_01",
            requirementID = "Req_ver_0.0.2_ID-3.0.0",
            suite = {Suites.REGRESSION, Suites.P1}
    )
    @Test(priority = 1)
    public void verifyCompanyFactsDetails() throws VerificationFailException, InterruptedException {
        GIVEN("User is on Globallogic.com website.");
        //navToGloballogicPage();
        browseMobileAboutScreen.getHamburgerMenu();
        WHEN("When navigate to the About page");
        browseAboutPage.browserCompanyFacts();
        THEN("Company facts are displayed.");
        browseAboutPage.verifyCompanyFacts();
    }
}



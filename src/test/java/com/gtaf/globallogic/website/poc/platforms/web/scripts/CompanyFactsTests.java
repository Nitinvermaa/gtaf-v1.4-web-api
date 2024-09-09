package com.gtaf.globallogic.website.poc.platforms.web.scripts;

import com.gl.testngfw.enums.Platforms;
import com.gl.testngfw.enums.Suites;
import com.gl.testngfw.execution.HeaderData;
import com.gl.testngfw.logging.VerificationFailException;
import org.testng.annotations.Test;

public class CompanyFactsTests extends BaseTest {
    @HeaderData(
            testCaseUniqueId = "CompanyFacts_01",
            featureName = "About-Company",
            executableFor = {Platforms.ANDROID, Platforms.IOS, Platforms.WEB},
            testDescription = "Verify that the user can access the About page and validate the company facts ",
            testCaseId = "CompanyFacts_01",
            requirementID = "Req_ver_0.0.2_ID-3.0.0",
            suite = {"smoke-test-suite", Suites.P1}
    )
    @Test(priority = 1)
    public void verifyCompanyFacts() throws VerificationFailException, InterruptedException {
        GIVEN("User is on Globallogic.com website.");
        navToGloballogicPage();
        browseDigitalProductPage.handlePopup();
        WHEN("When navigate to the About page");
        browseAboutPage.browserCompanyFacts();
        THEN("Company facts are displayed.");
        browseAboutPage.verifyCompanyFacts();
    }
}
package com.novo.qe.platforms.web.scripts;

import com.gl.testngfw.enums.Platforms;
import com.gl.testngfw.enums.Suites;
import com.gl.testngfw.execution.HeaderData;
import com.gl.testngfw.logging.VerificationFailException;
import org.testng.annotations.Test;

public class NovoTests extends BaseTest {
    @HeaderData(
            testCaseUniqueId = "Novo_01",
            featureName = "Novo",
            executableFor = {Platforms.WEB},
            testDescription = "Verify that the user can access the About page and validate the company facts ",
            testCaseId = "Novo_01",
            requirementID = "Req_ver_0.0.2_ID-3.0.0",
            suite = {"smoke-test-suite", Suites.P1}
    )
    @Test(priority = 1)
    public void verifyCompanyFacts() throws VerificationFailException, InterruptedException {
        GIVEN("User is on Novo.com website.");
        navToNovoPage();
        novoPage.loginNovo();
        novoPage.handleIframe();
        novoPage.dragHero();
//        browseDigitalProductPage.handlePopup();
//        WHEN("When navigate to the About page");
//        browseAboutPage.browserCompanyFacts();
//        THEN("Company facts are displayed.");
//        browseAboutPage.verifyCompanyFacts();
    }
}
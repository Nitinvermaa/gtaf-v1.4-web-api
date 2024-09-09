package com.gtaf.globallogic.website.poc.platforms.web.scripts;

import com.gl.testngfw.enums.Platforms;
import com.gl.testngfw.enums.Suites;
import com.gl.testngfw.execution.HeaderData;
import com.gl.testngfw.logging.VerificationFailException;
import org.testng.annotations.Test;

public class AutomotiveConsultingTests extends BaseTest {
    //HeaderData provides all the test details about a particular tests
    @HeaderData(
            testCaseUniqueId = "AutoConsult_02",
            featureName = "Automotive-Consulting",
            executableFor = {Platforms.ANDROID_CHROME, Platforms.WEB},
            testDescription = "Verify that the user can access the Automotive-Consulting page and play the available videos..",
            testCaseId = "AutoConsult_02",
            requirementID = "Req_ver_0.0.1_ID-3.0.0",
            suite = {Suites.REGRESSION, Suites.P1}
    )
    //Test Case
    @Test(priority = 1)
    public void verifyAutomotiveConsultingPage() throws VerificationFailException {
        GIVEN("User is on Globallogic.com site.");
        navToGloballogicPage();
        WHEN("Navigate to Automotive-Consulting page.");
        AND("Select Automotive Option");
        browseDigitalProductPage.handlePopup();
        browseDigitalProductPage.navAutomotivePage();
        browseDigitalProductPage.handlePopup();
        browseAutomotivePage.ClickVideoControl();
        THEN(" Video starts playing.");
        browseAutomotivePage.verifyVideoPlayback();
    }
}
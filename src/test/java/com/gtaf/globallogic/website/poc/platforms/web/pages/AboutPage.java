package com.gtaf.globallogic.website.poc.platforms.web.pages;

import com.gl.testngfw.api.ScreenPattern;
import com.gl.testngfw.api.WebDriverExtension;
import com.gl.testngfw.api.WebUiControl;
import com.gl.testngfw.enums.SeleniumElementType;
import com.gl.testngfw.logging.VerificationFailException;
import com.gl.testngfw.logging.Verify;

public class AboutPage extends ScreenPattern implements WebDriverExtension {
    private static final String ABOUT_NavLink = "//*[@id='menu-item-56298']//a[@class='nav-link' and text()='About']";
    private static final String AboutUs_NavLink = "//*[@id='menu-item-56299']/a";
    private static final String CompanyFacts_TitleText = "//*[@class='event-text' and text()='GlobalLogic Company Facts At-A-Glance']";
    private static final String CompanyFacts_Text_1 = "//*[text()='500+ active clients']";
    private static final String CompanyFacts_Text_2 = "//*[text()='Acquired by Hitachi Ltd. in 2021']";
    private static final String CompanyFacts_Text_3 = "//*[text()='70+ private label customer labs']";

    public WebUiControl getABOUT_NavLink() {
        return getUIControl(ABOUT_NavLink, "Web: ABOUT navigation link field", SeleniumElementType.BY_XPATH);
    }

    public WebUiControl getAboutUs_NavLink() {
        return getUIControl(AboutUs_NavLink, "Web: About Us  navigation link field", SeleniumElementType.BY_XPATH);
    }

    public WebUiControl getCompanyFacts_TitleText() {
        return getUIControl(CompanyFacts_TitleText, "Web: Company facts title heading", SeleniumElementType.BY_XPATH);
    }

    public WebUiControl getCompanyFacts_Text_1() {
        return getUIControl(CompanyFacts_Text_1, "Web: Company facts highlights 1", SeleniumElementType.BY_XPATH);
    }

    public WebUiControl getCompanyFacts_Text_2() {
        return getUIControl(CompanyFacts_Text_2, "Web: Company facts highlights 2", SeleniumElementType.BY_XPATH);
    }

    public WebUiControl getCompanyFacts_Text_3() {
        return getUIControl(CompanyFacts_Text_3, "Web: Company facts highlights 3", SeleniumElementType.BY_XPATH);
    }

    //Verify user can navigate the About page and get the company facts successfully.
    public void browserCompanyFacts() throws InterruptedException {
        Thread.sleep(5000);
        getABOUT_NavLink().isFound(10);
        //Click on ABOUT option
        mouseHover(getABOUT_NavLink());
        //Select Automotive option from drop down
        Thread.sleep(5000);
        getAboutUs_NavLink().click();
        //Navigate to Case Study Video to play
        ScrollToElement(getCompanyFacts_TitleText());
        //Forcefully need to add thread.sleep, to load video control
        Thread.sleep(5000);
    }

    public void verifyCompanyFacts() throws VerificationFailException {
        String fact1 = getCompanyFacts_Text_1().getText();
        String fact2 = getCompanyFacts_Text_2().getText();
        String fact3 = getCompanyFacts_Text_3().getText();
        Verify.verifyEquals("500+ active clients", fact1);
        Verify.verifyEquals("Acquired by Hitachi Ltd. in 2021", fact2);
        Verify.verifyEquals("70+ private label customer labs", fact3);
    }

    public void verifyAboutDetails() throws VerificationFailException {
        String fact1 = getCompanyFacts_Text_1().getText();
        Verify.verifyEquals("600+ active clients", fact1);
    }
}

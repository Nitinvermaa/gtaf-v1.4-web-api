package com.gtaf.globallogic.website.poc.platforms.web.pages;

import com.gl.testngfw.api.ScreenPattern;
import com.gl.testngfw.api.WebDriverExtension;
import com.gl.testngfw.api.WebUiControl;
import com.gl.testngfw.enums.SeleniumElementType;

public class DigitalProductEngineeringServicesPage extends ScreenPattern implements WebDriverExtension {
    //Declaration of X-path for Digital Product Engineering Services Page
    private static final String OK_PopupBtw = "//*[@id='CybotCookiebotDialogBodyLevelButtonLevelOptinAllowAll']";
    private static final String SERVICES_NavLink = "//*[@id='menu-item-56264']/a";
    private static final String Automotive_NavLink = "//*[@id='menu-item-57010']/a";

    //Declaration of UI web controls of Digital Product Engineering Services Page
    public WebUiControl getOK_PopupBtw() {
        return getUIControl(OK_PopupBtw, "Web: OK button on 'We value your privacy' Popup", SeleniumElementType.BY_XPATH);
    }
    public WebUiControl getSERVICES_NavLink() {
        return getUIControl(SERVICES_NavLink, "Web: SERVICES navigation link field", SeleniumElementType.BY_XPATH);
    }

    public WebUiControl getAutomotive_NavLink() {
        return getUIControl(Automotive_NavLink, "Web: Automotive navigation link field", SeleniumElementType.BY_XPATH);
    }

    public void handlePopup(){
        if (getOK_PopupBtw().isFound(5)) {
            getOK_PopupBtw().click();
        }
    }
    public void navAutomotivePage(){
        getSERVICES_NavLink().isFound(3);
        //Click on SERVICE option
        mouseHover(getSERVICES_NavLink());
        //Wait for Automotive page
        getAutomotive_NavLink().isFound(2);
        //Select Automotive option from drop down
        getAutomotive_NavLink().click();
    }
}


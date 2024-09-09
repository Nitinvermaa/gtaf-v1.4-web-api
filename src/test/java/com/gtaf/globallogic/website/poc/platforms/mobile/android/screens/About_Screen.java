package com.gtaf.globallogic.website.poc.platforms.mobile.android.screens;

import com.gl.testngfw.api.MobileUiControl;
import com.gl.testngfw.api.ScreenPattern;
import com.gl.testngfw.api.WebDriverExtension;
import com.gl.testngfw.api.WebUiControl;
import com.gl.testngfw.enums.MobileElementType;
import com.gl.testngfw.enums.SeleniumElementType;
import com.gl.testngfw.logging.VerificationFailException;
import com.gl.testngfw.logging.Verify;
import com.gtaf.globallogic.website.poc.platforms.web.pages.DigitalProductEngineeringServicesPage;
import io.appium.java_client.remote.SupportsContextSwitching;

import java.util.Set;

public class About_Screen extends ScreenPattern {
        //Declaration of X-path Automotive Consulting Software Development Services Page
    private static final String OK_PopupBtw = "//*[@text='Ok']";
    private static final String Hamburger_Menu = "//*[@class='android.view.View' and (./preceding-sibling::* | ./following-sibling::*)[@contentDescription='GlobalLogic'] and ./*[@class='android.widget.TextView']]";

    public MobileUiControl getOK_PopupBtw() {
        return getUIControl(OK_PopupBtw, "Mobile: OK button on 'We value your privacy' Popup", MobileElementType.BY_XPATH);
    }
    public MobileUiControl getHamburger_Menu() {
        return getUIControl(Hamburger_Menu, "Mobile: Hamburger menu click", MobileElementType.BY_XPATH);
    }

    //Get Hamburger Menu to get more menu options
    public void getHamburgerMenu() {
        //
        Set<String> contextNames = ((SupportsContextSwitching) getDriver()).getContextHandles();
        for (String contextName : contextNames) {
            if (contextName.contains("CHROMIUM"))
                ((SupportsContextSwitching) getDriver()).context(contextName);
        }

       getOK_PopupBtw().isFound(3);
       getOK_PopupBtw().click();
        getHamburger_Menu().isFound(3);
        getHamburger_Menu().click();
    }
}


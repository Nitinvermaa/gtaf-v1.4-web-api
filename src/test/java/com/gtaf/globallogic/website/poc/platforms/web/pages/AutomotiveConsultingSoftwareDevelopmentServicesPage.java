package com.gtaf.globallogic.website.poc.platforms.web.pages;

import com.gl.testngfw.api.ScreenPattern;
import com.gl.testngfw.api.WebDriverExtension;
import com.gl.testngfw.api.WebUiControl;
import com.gl.testngfw.enums.SeleniumElementType;
import com.gl.testngfw.logging.VerificationFailException;
import com.gl.testngfw.logging.Verify;

public class AutomotiveConsultingSoftwareDevelopmentServicesPage extends ScreenPattern implements WebDriverExtension {
    //Object creation of Digital_Product_Engineering_Services_Page class
    //Digital_Product_Engineering_Services_Page DigitalProduct = new Digital_Product_Engineering_Services_Page();
    //Declaration of X-path Automotive Consulting Software Development Services Page
    private static final String CaseStudy_TitleHeading = "//*[@class='my-title heading-text']";
    private static final String Video_Control = "//*[@id='vi-video-1-container']/a";
    private static final String Video_TitleText = "//*[@id='movie_player']/div[3]/div[2]/div/a";
    private static final String PlayerClose_Btw = "//*[@id='myModal-n_B0cr2Wh40']/div/div/div[1]/button";
    private static final String Player_iFrame = "player";

    //Declaration of UI web controls of Automotive Consulting Software Development Services Page
    public WebUiControl getCaseStudy_TitleHeading() {
        return getUIControl(CaseStudy_TitleHeading, "Web: Case-Study title heading", SeleniumElementType.BY_XPATH);
    }

    public WebUiControl getVideo_Control() {
        return getUIControl(Video_Control, "Web: Video control field", SeleniumElementType.BY_XPATH);
    }

    public WebUiControl getVideo_TitleText() {
        return getUIControl(Video_TitleText, "Web: Video title heading on playing video", SeleniumElementType.BY_XPATH);
    }

    public WebUiControl getPlayerClose_Btw() {
        return getUIControl(PlayerClose_Btw, "Web: Video player close button", SeleniumElementType.BY_XPATH);
    }

    public WebUiControl getPlayer_iFrame() {
        return getUIControl(Player_iFrame, "Web: Video player iframe", SeleniumElementType.BY_ID);
    }

    //Verify user can navigate the Automotive page and play Case-Study video successfully.
    public void verifyVideoPlayback() throws VerificationFailException {
        //Switch to frame window to get close button
        switchToFrame("ply-video");
        //Wait for video player iFrame
        getPlayer_iFrame().isFound(5);
        //Click on video player iFrame
        getPlayer_iFrame().click();
        //Get Video title in variable
        String a = getVideo_TitleText().getText();
        //Verify Video title to check video is played
        Verify.verifyEquals("GlobalLogic Demonstrates the Cars of the Future", a);
        //Switch to parent
        switchToParentFrame();
        //Close video
        getPlayerClose_Btw().click();
    }

    public void ClickVideoControl() {
        ScrollToElement(getVideo_Control());
        //Forcefully need to add thread.sleep, to load video control
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        //Click on Video Play button to play video
        getVideo_Control().click();
    }
}



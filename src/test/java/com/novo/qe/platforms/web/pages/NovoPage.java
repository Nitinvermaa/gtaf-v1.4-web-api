package com.novo.qe.platforms.web.pages;

import com.gl.testngfw.api.ScreenPattern;
import com.gl.testngfw.api.WebDriverExtension;
import com.gl.testngfw.api.WebUiControl;
import com.gl.testngfw.enums.SeleniumElementType;
import com.gl.testngfw.logging.VerificationFailException;
import com.gl.testngfw.logging.Verify;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.Set;

public class NovoPage extends ScreenPattern implements WebDriverExtension {
    private static final String SignIn_With_Adobe_Btn = "submit-button-ims";
    private static final String Email_Input_Field = "//input[@type='email']";
    private static final String Password_Input_Field = "//input[@id='PasswordPage-PasswordField']";
    private static final String Continue_Button = "//button[@data-id='EmailPage-ContinueButton']";
    private static final String Continue_Button_Pwd = "//button[@data-id='PasswordPage-ContinueButton']";
    private static final String iFrame_id = "exc-app-sandbox-0.3887611339762165";
    private static final String Dialog_Overlay = "//div[@role='dialog']";
    private static final String create_Button = "//button[@class='granite-collection-create foundation-toggleable-control _coral-Button _coral-Button--cta']";
    private static final String Page_Option = "//coral-list-item-content[text()='Page']";
    private static final String Content_Page_Selection = "//coral-card-title[text()='Content Page']";
    //    private static final String Next_Button = "//coral-button-label[@class='_coral-Button-label' and text()='Next']";
    private static final String Next_Button = "//button[@class='foundation-layout-inline2-item foundation-wizard-control _coral-Button _coral-Button--cta']";
    private static final String TitleAndTags_Label = "//h2[@class='coral-Form-fieldset-legend' and text()='Title and Tags']";
    private static final String Title_Input = "coral-id-16";
    //    private static final String Create_Page_Button ="//button[@class='foundation-layout-inline2-item foundation-wizard-control _coral-Button _coral-Button--cta]";
    private static final String Create_Page_Button = "//button[.//coral-button-label[text()='Create']]";
    private static final String Page_Created_Dialog = "//div[@class='_coral-Dialog _coral-Dialog--success is-open']";
    private static final String Dialog_Button_Done = "//button[@class='_coral-Button _coral-Button--primary']";
    private static final String Dialog_Button_Open = "//button[@class='_coral-Button _coral-Button--cta']";
    //    private static final String DragComponentHere_Option = "//div[@data-type='Editable' and @title='Container [Root]']";
    private static final String DragComponentHere_Option = "//div[@data-type='Editable'][2]";
    private static final String DragComponentHere_Option2 = "//div[contains(@data-path, '/content/nni/us/en/%s')]";
    private static final String SelectAnotherModeDropDown = "//a[@title='Select another mode']";
    private static final String EditOptionDropdown = "//coral-list-item-content[@class='_coral-Menu-itemLabel']";
    private static final String InsertNewComponentDialog = "coral-id-504";
    private static final String InsertComponentButton = "//button[@title='Insert component']";
    private static final String InsertComponentSearchInput ="//input[@type='search']";
    private static final String InsertHeroComponent = "//div[@class='foundation-collection-item-title' and text()='Hero']";
    private static final String HeroTileComponent = "//span[@class='cq-Overlay--component-name' and text()='Hero']//parent::div[@data-type='Editable']";

    private static final String ABOUT_NavLink = "//*[@id='menu-item-56298']//a[@class='nav-link' and text()='About']";
    private static final String AboutUs_NavLink = "//*[@id='menu-item-56299']/a";
    private static final String CompanyFacts_TitleText = "//*[@class='event-text' and text()='GlobalLogic Company Facts At-A-Glance']";
    private static final String CompanyFacts_Text_1 = "//*[text()='500+ active clients']";
    private static final String CompanyFacts_Text_2 = "//*[text()='Acquired by Hitachi Ltd. in 2021']";
    private static final String CompanyFacts_Text_3 = "//*[text()='70+ private label customer labs']";
    public static String Page_Name = "";

    public WebUiControl getSignInWithAdobe_Button() {
        return getUIControl(SignIn_With_Adobe_Btn, "Web: Sign In Button Adobe", SeleniumElementType.BY_ID);
    }

    public WebUiControl getEmailId_Input() {
        return getUIControl(Email_Input_Field, "Web: Email Input", SeleniumElementType.BY_XPATH);
    }

    public WebUiControl getPassword_Input() {
        return getUIControl(Password_Input_Field, "Web: Password Input", SeleniumElementType.BY_XPATH);
    }

    public WebUiControl getContinue_Btn() {
        return getUIControl(Continue_Button, "Web: Continue Button", SeleniumElementType.BY_XPATH);
    }

    public WebUiControl getContinueOnPwd_Btn() {
        return getUIControl(Continue_Button_Pwd, "Web: Continue Button Password", SeleniumElementType.BY_XPATH);
    }

    public WebUiControl getCreate_Button() {
        return getUIControl(create_Button, "Web: Dialog Close Iframe", SeleniumElementType.BY_XPATH);
    }

    public WebUiControl getPage_Option() {
        return getUIControl(Page_Option, "Web: Page Option", SeleniumElementType.BY_XPATH);
    }

    public WebUiControl getContentPage_Option() {
        return getUIControl(Content_Page_Selection, "Web: Content Page Option", SeleniumElementType.BY_XPATH);
    }

    public WebUiControl getNext_Button() {
        return getUIControl(Next_Button, "Web: Next Button", SeleniumElementType.BY_XPATH);
    }

    public WebUiControl getTitleAndTags_Label() {
        return getUIControl(TitleAndTags_Label, "web: Title and Tags Label", SeleniumElementType.BY_XPATH);
    }

    public WebUiControl getCreatePage_Final_Button() {
        return getUIControl(Create_Page_Button, "web: Create Page", SeleniumElementType.BY_XPATH);
    }

    public WebUiControl getTitleInput_Feild() {
        return getUIControl(Title_Input, "web: Title Input", SeleniumElementType.BY_ID);
    }

    public WebUiControl getPageCreated_Dialog() {
        return getUIControl(Page_Created_Dialog, "web: Page Creation Dialog", SeleniumElementType.BY_XPATH);
    }

    public WebUiControl getDialogDone_Button() {
        return getUIControl(Dialog_Button_Done, "web: Title and Tags Label", SeleniumElementType.BY_XPATH);
    }

    public WebUiControl getDialogOpen_Button() {
        return getUIControl(Dialog_Button_Open, "web: Title and Tags Label", SeleniumElementType.BY_XPATH);
    }

    public WebUiControl getSelectAnotherMode_DropDown() {
        return getUIControl(SelectAnotherModeDropDown, "Web: Select Another Mode", SeleniumElementType.BY_XPATH);
    }

    public WebUiControl getSelectEditModeOption() {
        return getUIControl(EditOptionDropdown, "Web: Edit Option Another Mode", SeleniumElementType.BY_XPATH);
    }


    public WebUiControl getDragComponentHere_Option() {
        return getUIControl(DragComponentHere_Option, "Web: Drag Components here", SeleniumElementType.BY_XPATH);
    }

    public WebUiControl getAddedHeroComponent() {
        return getUIControl(HeroTileComponent, "Web: Insert Components here", SeleniumElementType.BY_XPATH);
    }

    public WebUiControl getInsertComponentDialog() {
        return getUIControl(InsertNewComponentDialog, "Web: Insert Components here", SeleniumElementType.BY_XPATH);
    }

    public WebUiControl getInsertComponentSearchInput() {
        return getUIControl(InsertComponentSearchInput, "Web: Insert Components here", SeleniumElementType.BY_XPATH);
    }

    public WebUiControl getInsertComponentHeroOption() {
        return getUIControl(InsertHeroComponent, "Web: Insert Components here", SeleniumElementType.BY_XPATH);
    }

    public WebUiControl getInsertComponentAddButton() {
        return getUIControl(InsertComponentButton, "Web: Insert Components here", SeleniumElementType.BY_XPATH);
    }

    public WebUiControl getDragComponentHere_Option2(String pageTitle) {
        return getUIControl(String.format(DragComponentHere_Option2, pageTitle), "Web: Drag Components here", SeleniumElementType.BY_XPATH);
    }


    public WebUiControl getIframesList() {
        return getUIControl("iframe", "Web: List Iframe", SeleniumElementType.BY_TAG_NAME);
    }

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

    public void loginNovo() throws InterruptedException {
        Thread.sleep(5000);
        getEmailId_Input().isFound(10);
        getEmailId_Input().sendText("mohak.r.barokar@globallogic.com");
        Thread.sleep(3000);
        getContinue_Btn().click();
        getPassword_Input().isFound(10);
        getPassword_Input().sendText("Tech@8092");
        getContinueOnPwd_Btn().click();
        getWebDriver().findElements(getContinue_Btn().getElement());
    }

    public void handleIframe() throws InterruptedException {
        Thread.sleep(5000);
//        List<WebElement> iframes =   getIframesList();
        List<WebElement> iframes = getWebDriver().findElements(By.tagName("iframe"));

//        // Print the number of iframes found
//        System.out.println("Total iframes: " + iframes.size());
//

        getWebDriver().switchTo().frame(iframes.get(0));
        Thread.sleep(5000);
        getCreate_Button().isFound(20);
        getCreate_Button().click();
        getPage_Option().click();
        getContentPage_Option().isFound(10);
        getContentPage_Option().click();
//        List<WebElement> iframesNew = getWebDriver().findElements(By.tagName("iframe"));
//        System.out.println("Iframes Found : "+ iframesNew.size());
//        getWebDriver().switchTo().frame(iframesNew.get(0));
//        getWebDriver().navigate().refresh();

        WebDriverWait wait = new WebDriverWait(getWebDriver(), Duration.ofSeconds(10));
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(Next_Button)));
        element.click();

//        if(getNext_Button().isEnabled()){
//            System.out.println("Get Next Button found and is enabled");
//        };
//        getNext_Button().click();
        getTitleAndTags_Label().isFound(20);
        Random random = new Random();

        // Generate a random number between 1000 and 9999
        int randomFourDigit = 1000 + random.nextInt(9000);
        Page_Name = "Test_" + randomFourDigit;
        getTitleInput_Feild().sendText(Page_Name);
        getCreatePage_Final_Button().click();
        getPageCreated_Dialog().isFound(10);
        getDialogOpen_Button().click();

        // Get the current window handle (main tab)
        String originalWindow = getWebDriver().getWindowHandle();

        // Wait for the new tab to open and get all window handles
        Set<String> windowHandles = getWebDriver().getWindowHandles();
        Iterator<String> iterator = windowHandles.iterator();

        while (iterator.hasNext()) {
            String handle = iterator.next();
            if (!handle.equals(originalWindow)) {
                // Switch to the new tab
                getWebDriver().switchTo().window(handle);
                break;
            }
        }

        // Perform actions on the new tab
        System.out.println("Title of new tab: " + getWebDriver().getTitle());

        // Optionally, switch back to the original tab
//        getWebDriver().switchTo().window(originalWindow);

    }

    public void dragHero() throws InterruptedException {
        Thread.sleep(10000);
        getSelectAnotherMode_DropDown().click();
        getSelectEditModeOption().isFound(5);
        getSelectEditModeOption().click();
//        List<WebElement> iframes = getWebDriver().findElements(By.tagName("iframe"));
//        System.out.println("Total iframes: " + iframes.size());
//        getWebDriver().switchTo().frame(iframes.get(0));

        if (getDragComponentHere_Option().isFound(10)) {
            System.out.println("Drag Component Found");
            ScrollToElement(getDragComponentHere_Option());
        } else {
            System.out.println("Drag Component Not Found");
        }
        getDragComponentHere_Option().click();
        getInsertComponentAddButton().isFound(10);
        getInsertComponentAddButton().click();
        getInsertComponentDialog().isFound(10);
        getInsertComponentSearchInput().sendText("hero");
        getInsertComponentHeroOption().isFound(10);
        getInsertComponentHeroOption().click();
        getAddedHeroComponent().isFound(10);
    }


}


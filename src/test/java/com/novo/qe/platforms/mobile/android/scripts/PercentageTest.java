//package com.novo.qe.platforms.mobile.android.scripts;
//
//import com.gl.testngfw.enums.Platforms;
//import com.gl.testngfw.enums.Suites;
//import com.gl.testngfw.execution.HeaderData;
//import com.gl.testngfw.logging.VerificationFailException;
//import org.testng.annotations.Test;
//
//public class PercentageTest extends BaseTestMobile{
//    //HeaderData provides all the test details about a particular tests
//    @HeaderData(
//            testCaseUniqueId = "Percentage-of-Number-02",
//            featureName = "Login",
//            executableFor = {Platforms.ANDROID},
//            testDescription = "Verify calculator is supporting to add two numbers with accurate results",
//            testCaseId = "Percentage-of-Number-02",
//            requirementID = "Req_ver_0.0.1_ID-3.0.0",
//            suite = {Suites.REGRESSION, Suites.P1}
//
//    )
//    //Test case 2 - calculate the % of the number
//    //When user wants to calculate the % numbers using calculator application
//    @Test(priority = 2)
//    public void AddTwoNumbers() throws VerificationFailException {
//        //Adding two numbers
//        GIVEN("User is on calculator application");
//        //when user is on calculator application and enter 23 as first number
//        WHEN("User enter 239");
//        calculatorScreen.EnterNumbers("239");
//        //User is pressing plus button for adding another number
//        calculatorScreen.getAdd_Btw().click();
//        //when user is on calculator application and enter 17 as second number
//        AND("User add 17 to the number");
//        calculatorScreen.EnterNumbers("17");
//        //User is getting 40 as total of two numbers
//        THEN("Addition of numbers will be 40");
//        calculatorScreen.getEqual_Btw().click();
//        //Verify the addition of two numbers as result is correct
//        calculatorScreen.VerifyAdditionResults();
//    }
//
//}

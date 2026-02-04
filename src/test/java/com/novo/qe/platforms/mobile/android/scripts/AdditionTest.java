//package com.novo.qe.platforms.mobile.android.scripts;
//
//import com.gl.testngfw.enums.Platforms;
//import com.gl.testngfw.enums.Suites;
//import com.gl.testngfw.execution.HeaderData;
//import com.gl.testngfw.logging.VerificationFailException;
//import org.testng.annotations.Test;
//
//public class AdditionTest extends BaseTestMobile {
//    //HeaderData provides all the test details about a particular tests
//    @HeaderData(
//            testCaseUniqueId = "Add-Numbers-01",
//            featureName = "Login",
//            executableFor = {Platforms.ANDROID},
//            testDescription = "Verify calculator is supporting to add two numbers with accurate results",
//            testCaseId = "Add-Numbers-01",
//            requirementID = "Req_ver_0.0.1_ID-3.0.0",
//            suite = {Suites.REGRESSION, Suites.P1}
//
//    )
//    //Test case 1 - add two numbers
//    //When user wants to add two numbers using calculator application
//    @Test(priority = 1)
//    public void AddTwoNumbers() throws VerificationFailException {
//        //Adding two numbers
//        GIVEN("User is on calculator application");
//        //when user is on calculator application and enter 23 as first number
//        WHEN("User enter 23");
//        calculatorScreen.EnterNumbers("23");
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
//}

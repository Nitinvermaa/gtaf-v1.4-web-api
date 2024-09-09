package com.gtaf.globallogic.website.poc.platforms.api.smoke_test_suite;

import com.gl.testngfw.enums.Platforms;
import com.gl.testngfw.enums.Suites;
import com.gl.testngfw.execution.HeaderData;
import com.gl.testngfw.logging.VerificationFailException;
import com.gl.testngfw.logging.Verify;
import com.gtaf.globallogic.website.poc.platforms.api.apiBaseTest;
import io.restassured.response.ValidatableResponse;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Map;

public class usersDetails extends apiBaseTest {

    //HeaderData provides all the test details about a particular tests
    @HeaderData(
            testCaseUniqueId = "ListOfUsers_01",
            featureName = "Users",
            executableFor = {Platforms.API},
            testDescription = "Get Users List",
            testCaseId = "ListOfUsers_01",
            requirementID = "Req_ver_0.0.4_ID-3.0.0",
            suite = {Suites.REGRESSION, Suites.P1}
    )
    @Test(priority = 1)
    //Test case 1 - get list of users
    public void getListOfUsers() throws VerificationFailException {
        GIVEN("User list is available");
        Map<String, String> header = getHeader();
        WHEN("Request for user list");
        ValidatableResponse response = getApiDriver().getRequest(BASE_URL + "/api/users", header);
        int status = response.extract().statusCode();
        THEN("User list is returned with 200 success status");
        Verify.verifyEquals(status, 200, "Verify Success Status");
        AND("Verification of user list is not empty");
        List data = response.extract().body().jsonPath().getList("data");
        Verify.verifyTrue(!data.isEmpty(), "The user list in the response body is not empty");
        AND("Email is validated with the expected one - george.bluth@reqres.in");
        String email = response.extract().body().jsonPath().getString("data[0].email");
        Verify.verifyEquals(email, "george.bluth@reqres.in");
    }

    @HeaderData(
            testCaseUniqueId = "GetUser_03",
            featureName = "Users",
            executableFor = {Platforms.API},
            testDescription = "Get specific user in the list",
            testCaseId = "GetUser_03",
            requirementID = "Req_ver_0.0.4_ID-3.0.0",
            suite = {Suites.REGRESSION, Suites.P1}
    )
    @Test(priority = 3)
    public void getUserNo101() throws VerificationFailException {
    GIVEN("User list is available");
    Map<String, String> header = getHeader();
    WHEN("Request for user list");
    ValidatableResponse response = getApiDriver().getRequest(BASE_URL + GET_USER_ENDPOINT, header);
    int status = response.extract().statusCode();
    THEN("User list is returned with 200 success status");
    Verify.verifyEquals(status, 200, "Verify Success Status");
    }
}

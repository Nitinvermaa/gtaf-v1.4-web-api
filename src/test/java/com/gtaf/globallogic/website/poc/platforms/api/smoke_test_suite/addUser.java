package com.gtaf.globallogic.website.poc.platforms.api.smoke_test_suite;

import com.gl.testngfw.enums.Platforms;
import com.gl.testngfw.enums.Suites;
import com.gl.testngfw.execution.HeaderData;
import com.gl.testngfw.logging.VerificationFailException;
import com.gl.testngfw.logging.Verify;
import com.google.gson.Gson;
import com.gtaf.globallogic.website.poc.platforms.api.apiBaseTest;
import com.gtaf.globallogic.website.poc.platforms.api.models.userBodyParameters;
import io.restassured.response.ValidatableResponse;
import org.testng.annotations.Test;

import java.util.Map;



public class addUser extends apiBaseTest {
    //HeaderData provides all the test details about a particular tests
    @HeaderData(
            testCaseUniqueId = "AddUser_02",
            featureName = "Users",
            executableFor = {Platforms.API},
            testDescription = "Add User in the list",
            testCaseId = "AddUser_02",
            requirementID = "Req_ver_0.0.4_ID-3.0.0",
            suite = {Suites.REGRESSION, Suites.P1}
    )
    @Test(priority = 2)
    public void addUser() throws VerificationFailException {
        GIVEN("User list is available");
        Map<String, String> header = getHeader();
        userBodyParameters user = new userBodyParameters();
        user.setName("Rashmi");
        user.setJob("QA");
        Gson gson = new Gson();
        String jsonBody = gson.toJson(user);
        WHEN("New user is added");
        ValidatableResponse response = getApiDriver().postRequest(BASE_URL + USER_ENDPOINT, header, jsonBody);
        int status = response.extract().statusCode();
        THEN("New user is added with 201 status");
        Verify.verifyEquals(status, 201, "Verify Success Status");
    }

}

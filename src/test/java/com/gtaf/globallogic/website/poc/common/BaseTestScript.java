package com.gtaf.globallogic.website.poc.common;

import com.gl.testngfw.api.RestAPIExtension;
import com.gl.testngfw.logging.FrameworkLogger;
import com.gl.testngfw.modles.PropertyModel;
import com.gl.testngfw.setup.InitializerScript;
import com.gl.testngfw.utility.FileUtil;
import com.gtaf.globallogic.website.poc.platforms.mobile.android.screens.About_Screen;
import com.gtaf.globallogic.website.poc.platforms.mobile.android.screens.CalculatorScreen;
import com.gtaf.globallogic.website.poc.platforms.web.pages.AboutPage;
import com.gtaf.globallogic.website.poc.platforms.web.pages.AutomotiveConsultingSoftwareDevelopmentServicesPage;
import com.gtaf.globallogic.website.poc.platforms.web.pages.DigitalProductEngineeringServicesPage;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.util.Map;


public class BaseTestScript extends InitializerScript {
    protected static Map<String, PropertyModel> projectConfig = getConfigData().getConfiguration().getProjectConfig();
    protected DigitalProductEngineeringServicesPage browseDigitalProductPage;
    protected AutomotiveConsultingSoftwareDevelopmentServicesPage browseAutomotivePage;
    protected AboutPage browseAboutPage;
    protected About_Screen browseMobileAboutScreen;
    protected CalculatorScreen calculatorScreen;

    //CUCUMBER used only code
   /* protected SearchScreen searchScreen;
    protected HomeScreen homeScreen;
    protected CalculatorScreen calculatorScreen;*/

    /* public BaseTestScript() {
         if(getTestCase().getExecutorType().equals(ExecutorType.CUCUMBER)){
             initScreens();
         }
     }*/
    @Override
    public void initScreens() {
        // ScreenFactory screenFactory = ScreenFactory.getInstance();
        if (isWeb()) {
            browseDigitalProductPage = new DigitalProductEngineeringServicesPage();
            browseAutomotivePage = new AutomotiveConsultingSoftwareDevelopmentServicesPage();
            browseAboutPage = new AboutPage();
        }

            /*searchScreen = screenFactory.getSearchScreen();
            homeScreen = screenFactory.getHomeScreen();*/
        try {
            if (isWeb()) {
                getWebDriver().get(projectConfig.get("BaseURL").getValue());

            }

        } catch (Exception e) {
            FrameworkLogger.logError(e);
        }

        if (isMobile()) {
            browseMobileAboutScreen = new About_Screen();
            calculatorScreen = new CalculatorScreen();
            //getDriver().get(projectConfig.get("BaseURL").getValue());
        }
        if (isWindowsDriver()) {
            /*calculatorScreen = new CalculatorScreen();*/
        }
    }


    private void captureNetworkLogs() throws IOException {
        RestAPIExtension restAPIHelper = new RestAPIExtension(false);
        String json = restAPIHelper.getJsonStringFromFile(getResultContainer().getNetworkLogFilePath());
        getJSONValue(json, getExecutionContainer().getLocalTestContext().getTestMethodName());
    }

    private void getJSONValue(String json, String testName) {
        JSONObject obj = new JSONObject(json);
        obj = obj.getJSONObject("log");
        JSONArray arr = obj.getJSONArray("entries");

        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < arr.length(); i++) {
            JSONObject request = arr.getJSONObject(i);
            request = request.getJSONObject("request");
            String url = request.getString("url");
            String status, time;
            if (url.contains("gloapis.globallogic.com")) {
                JSONObject response = arr.getJSONObject(i);
                JSONObject responseTime = response;

                response = response.getJSONObject("response");
                status = response.get("status") + "";
                time = responseTime.get("time") + "";
                stringBuilder.append(url).append(" --- ").append(status);
                stringBuilder.append(" --- ").append(time);
                stringBuilder.append(System.getProperty("line.separator"));
            }

            FileUtil.writeInFile(getReportFileDir() + "/Logs/" + testName + ".txt", stringBuilder.toString());
        }
    }
/*
    protected Map<String, Object> getExpectedMap(TestUser expectedResponse) {
        ObjectMapper mapper = new ObjectMapper();
        return mapper.convertValue(expectedResponse, new TypeReference<Map<String, Object>>() {
        });
    }*/
}

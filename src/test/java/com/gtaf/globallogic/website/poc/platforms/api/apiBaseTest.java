package com.gtaf.globallogic.website.poc.platforms.api;

import com.gl.testngfw.modles.PropertyModel;
import com.gl.testngfw.setup.InitializerScript;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Map;

public class apiBaseTest extends InitializerScript {
    //Create object of 'Configuration.json' properties file
    protected static Map<String, PropertyModel> projectConfig = getConfigData().getConfiguration().getProjectConfig();
    protected static final String BASE_URL = projectConfig.get("API_BaseURL").getValue();
    protected static final String USER_ENDPOINT = projectConfig.get("usersEndPoint").getValue();
    protected static final String GET_USER_ENDPOINT = projectConfig.get("getusersEndPoint").getValue();

    @NotNull
    protected static Map<String, String> getHeader() {
        Map<String, String> header = new HashMap<>();
        header.put("Content-Type", "application/json");
        header.put("charset", "utf-8");
        return header;
    }
}

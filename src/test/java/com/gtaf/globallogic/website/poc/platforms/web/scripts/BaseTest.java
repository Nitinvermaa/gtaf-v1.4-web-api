package com.gtaf.globallogic.website.poc.platforms.web.scripts;

import com.gtaf.globallogic.website.poc.common.BaseTestScript;

public class BaseTest extends BaseTestScript {

    protected void navToGloballogicPage() {
        getWebDriver().get(projectConfig.get("BaseURL").getValue());
    }
}

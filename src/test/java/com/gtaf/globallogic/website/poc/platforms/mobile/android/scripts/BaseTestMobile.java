package com.gtaf.globallogic.website.poc.platforms.mobile.android.scripts;

import com.gtaf.globallogic.website.poc.common.BaseTestScript;

public class BaseTestMobile extends BaseTestScript {
    protected void navToGloballogicPage() {
        getWebDriver().get(projectConfig.get("BaseURL").getValue());
    }
}

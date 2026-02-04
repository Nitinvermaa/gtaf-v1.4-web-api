package com.novo.qe.platforms.mobile.android.scripts;

import com.novo.qe.common.BaseTestScript;

public class BaseTestMobile extends BaseTestScript {
    protected void navToGloballogicPage() {
        getWebDriver().get(projectConfig.get("BaseURL").getValue());
    }
}

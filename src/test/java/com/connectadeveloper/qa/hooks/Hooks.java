package com.connectadeveloper.qa.hooks;

import com.connectadeveloper.qa.driver.DriverFactory;
import com.connectadeveloper.qa.utils.ScreenshotUtil;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.WebDriver;

public class Hooks {
    @Before
    public void beforeScenario() {
        DriverFactory.initDriver();
    }

    @After
    public void afterScenario(Scenario scenario) {
        WebDriver driver = DriverFactory.getDriver();
        if (scenario.isFailed()) {
            byte[] screenshot = ScreenshotUtil.captureBytes(driver);
            scenario.attach(screenshot, "image/png", scenario.getName());
            ScreenshotUtil.saveScreenshot(driver, scenario.getName());
        }
        DriverFactory.quitDriver();
    }
}

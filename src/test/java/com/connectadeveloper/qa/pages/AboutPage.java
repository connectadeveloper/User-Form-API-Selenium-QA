package com.connectadeveloper.qa.pages;

import org.openqa.selenium.WebDriver;

public class AboutPage extends BasePage {
    public AboutPage(WebDriver driver) {
        super(driver);
    }

    public boolean isDisplayed() {
        return currentUrl().contains("about") || pageContains("About") || pageContains("about");
    }
}

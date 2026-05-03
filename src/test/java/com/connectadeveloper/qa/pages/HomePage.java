package com.connectadeveloper.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {
    private final By nameInput = By.name("name");
    private final By submitButton = By.cssSelector("button[type='submit'], input[type='submit'], button");
    private final By aboutLink = By.xpath("//a[contains(translate(., 'ABOUT', 'about'), 'about') or contains(@href, 'about')]");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public boolean isDisplayed() {
        return pageContains("User") || pageContains("Form") || !driver.getTitle().isBlank();
    }

    public void enterName(String name) {
        type(nameInput, name);
    }

    public void submitForm() {
        click(submitButton);
    }

    public void goToAboutPage() {
        click(aboutLink);
    }
}

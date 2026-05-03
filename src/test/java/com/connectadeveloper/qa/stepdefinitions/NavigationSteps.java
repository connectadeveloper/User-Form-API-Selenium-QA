package com.connectadeveloper.qa.stepdefinitions;

import com.connectadeveloper.qa.config.ConfigReader;
import com.connectadeveloper.qa.driver.DriverFactory;
import com.connectadeveloper.qa.pages.AboutPage;
import com.connectadeveloper.qa.pages.HomePage;
import io.cucumber.java.en.*;

import static org.assertj.core.api.Assertions.assertThat;

public class NavigationSteps {
    private HomePage homePage;
    private AboutPage aboutPage;

    @Given("I open the application home page")
    public void iOpenTheApplicationHomePage() {
        DriverFactory.getDriver().get(ConfigReader.get("baseUrl"));
        homePage = new HomePage(DriverFactory.getDriver());
    }

    @Then("the home page should be displayed")
    public void theHomePageShouldBeDisplayed() {
        assertThat(homePage.isDisplayed()).isTrue();
    }

    @When("I navigate to the about page")
    public void iNavigateToTheAboutPage() {
        homePage.goToAboutPage();
        aboutPage = new AboutPage(DriverFactory.getDriver());
    }

    @Then("the about page should be displayed")
    public void theAboutPageShouldBeDisplayed() {
        assertThat(aboutPage.isDisplayed()).isTrue();
    }
}

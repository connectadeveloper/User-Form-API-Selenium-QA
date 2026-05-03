package com.connectadeveloper.qa.stepdefinitions;

import com.connectadeveloper.qa.driver.DriverFactory;
import com.connectadeveloper.qa.pages.HomePage;
import io.cucumber.java.en.*;

import static org.assertj.core.api.Assertions.assertThat;

public class UserFormSteps {
    private HomePage homePage;

    @When("I enter user name {string}")
    public void iEnterUserName(String name) {
        homePage = new HomePage(DriverFactory.getDriver());
        homePage.enterName(name);
    }

    @When("I submit the user form")
    public void iSubmitTheUserForm() {
        if (homePage == null) {
            homePage = new HomePage(DriverFactory.getDriver());
        }
        homePage.submitForm();
    }

    @Then("I should see submitted name {string}")
    public void iShouldSeeSubmittedName(String name) {
        assertThat(DriverFactory.getDriver().getPageSource()).contains(name);
    }

    @Then("the application should remain stable after empty submission")
    public void theApplicationShouldRemainStableAfterEmptySubmission() {
        assertThat(DriverFactory.getDriver().getTitle()).isNotNull();
        assertThat(DriverFactory.getDriver().getCurrentUrl()).isNotBlank();
    }
}

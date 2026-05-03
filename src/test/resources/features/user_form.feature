@userForm
Feature: User Form Application

  @smoke @navigation
  Scenario: Verify home page loads successfully
    Given I open the application home page
    Then the home page should be displayed

  @smoke @navigation
  Scenario: Verify about page loads successfully
    Given I open the application home page
    When I navigate to the about page
    Then the about page should be displayed

  @regression @form
  Scenario Outline: Submit user name successfully
    Given I open the application home page
    When I enter user name "<name>"
    And I submit the user form
    Then I should see submitted name "<name>"

    Examples:
      | name   |
      | Akash  |
      | Nisha  |

  @regression @negative
  Scenario: Submit empty user name
    Given I open the application home page
    When I submit the user form
    Then the application should remain stable after empty submission

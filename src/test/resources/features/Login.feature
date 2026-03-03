
Feature: Login feature

@smoke
  Scenario: Verify user is able to login successfully
    Given user open toolsQa website
    When user enters "riayadav" in  userName
    And user enter password
    And user clicks on login button
    Then user should be able to login successfully


    Scenario: Verify user is able to logout successfully
      Given user open toolsQa website
      When user enters "riayadav" in  userName
      And user enter password
      And user clicks on login button
      And user should be able to login successfully
      And user clicks on logout button
      Then user should be log out succesfully

  Scenario Outline: Verify user is able to logout successfully
    Given user open toolsQa website
    When user enters "<userName>" in  userName
    And user enter password
    And user clicks on login button
    And user should be able to login successfully
    And user clicks on logout button
    Then user should be log out succesfully

    Examples:
    |userName|
    |riayadav|


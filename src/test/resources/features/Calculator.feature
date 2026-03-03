Feature: Calculator

  Scenario: Add two numbers successfully
    Given user enters 10 and 20
    When the user adds the numbers
    Then the result should be 30


  Scenario: Multiply two numbers successfully
    Given user enters 10 and 20
    When the user multiply the numbers
    Then the result should be 200
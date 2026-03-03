Feature: To verify add to cart functionality

  @ecommerce
  Scenario: Verify user is able to add an item to the cart
    Given user opens "https://rahulshettyacademy.com/client/#/auth/login" website
    When user enters "riayadav443@gmail.com" in email
    And  user enters "03Ajay@ria" in password
    And user clicks on Login button
    And user search for "ZARA COAT 3"
    And user clicks on add to cart
    Then user should be able to see "ZARA COAT 3" item in the cart


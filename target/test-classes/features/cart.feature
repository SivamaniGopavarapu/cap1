Feature: Cart Functionality

  Scenario: Add product to cart
    Given user launches Amazon application
    When user searches for "laptop"
    And user opens a product
    And user adds product to cart
    Then product should be added to cart

  Scenario: Verify product added to cart successfully
    Given user launches Amazon application
    When user searches for "laptop"
    And user opens a product
    And user adds product to cart
    Then cart count should be updated

  Scenario: Remove product from cart
    Given user launches Amazon application
    When user searches for "laptop"
    And user opens a product
    And user adds product to cart
    And user removes product from cart
    Then product should be removed from cart

  Scenario: Verify cart is empty after removal
    Given user launches Amazon application
    When user searches for "laptop"
    And user opens a product
    And user adds product to cart
    And user removes product from cart
    Then cart should be empty

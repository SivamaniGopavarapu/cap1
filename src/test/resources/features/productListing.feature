Feature: Product Listing

  Scenario: Verify product listing page displays multiple products
    Given user launches Amazon application
    When user searches for "headphones"
    Then multiple products should be displayed

  Scenario: Apply price filter and verify filtered results
    Given user launches Amazon application
    When user searches for "headphones"
    And user applies price filter
    Then filtered results should be displayed

  Scenario: Apply brand filter and verify filtered results
    Given user launches Amazon application
    When user searches for "mobile"
    And user applies brand filter
    Then filtered results should be displayed

  Scenario: Clear applied filters and verify results reset
    Given user launches Amazon application
    When user searches for "mobile"
    And user clears all filters
    Then product results should be reset

Feature: Product Sorting

  Scenario: Sort products by Price: Low to High
    Given user launches Amazon application
    When user searches for "laptop"
    And user sorts products by "Price: Low to High"
    Then products should be sorted accordingly

  Scenario: Sort products by Customer Review
    Given user launches Amazon application
    When user searches for "laptop"
    And user sorts products by "Avg. Customer Review"
    Then products should be sorted accordingly

  Scenario: Verify sorting reflects correctly in product list
    Given user launches Amazon application
    When user searches for "laptop"
    And user sorts products
    Then sorting should reflect correctly

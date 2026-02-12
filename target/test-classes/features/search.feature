Feature: Amazon Search

  Scenario: Search for a product using valid keyword
    Given user launches Amazon application
    When user searches for "laptop"
    Then search results page should be displayed

  Scenario: Search for a product using invalid keyword
    Given user launches Amazon application
    When user searches for "tdytdyjdky"
    Then search results page should be displayed for invalid

  Scenario: Search for a product using special characters
    Given user launches Amazon application
    When user searches for "@@@###"
    Then search results page should be displayed
  
  Scenario: Verify search results page is displayed
    Given user launches Amazon application
    When user searches for "mobile"
    Then search results page should be displayed

  Scenario: Verify products are listed based on search keyword
    Given user launches Amazon application
    When user searches for "mobile"
    Then products should be listed based on search keyword

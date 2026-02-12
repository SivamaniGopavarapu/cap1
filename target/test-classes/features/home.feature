Feature: Amazon Home Page
  
  Scenario: Verify Amazon home page loads successfully
    Given user launches Amazon application
    Then Amazon home page should be displayed

  Scenario: Verify location selection popup handling
    Given user launches Amazon application
    Then location selection popup should be handled

  Scenario: Verify presence of search box on home page
    Given user launches Amazon application
    Then search box should be visible

  Scenario: Verify presence of category navigation menu
    Given user launches Amazon application
    Then category navigation menu should be displayed

  Scenario: Verify presence of banners and deals section
    Given user launches Amazon application
    Then banners and deals section should be displayed
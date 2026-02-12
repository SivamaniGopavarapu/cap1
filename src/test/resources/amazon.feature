Feature: Amazon Automation Without Login
  This feature validates core Amazon functionalities
  without login, payment, or order placement.

  # ---------------- Home Page ----------------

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

  # ---------------- Search Module ----------------

  Scenario: Search for a product using valid keyword
    Given user launches Amazon application
    When user searches for "laptop"
    Then search results page should be displayed

  Scenario: Search for a product using invalid keyword
    Given user launches Amazon application
    When user searches for "###@@@"
    Then search results page should be displayed

  Scenario: Search for a product using special characters
    Given user launches Amazon application
    When user searches for "@@@###"
    Then search results page should be displayed

  Scenario: Verify products are listed based on search keyword
    Given user launches Amazon application
    When user searches for "mobile"
    Then products should be listed based on search keyword

  # ---------------- Product Listing ----------------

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

  # ---------------- Sorting Module ----------------

  Scenario: Sort products by Price: Low to High
    Given user launches Amazon application
    When user searches for "laptop"
    And user sorts products by "Price: Low to High"
    Then products should be sorted accordingly

  Scenario: Sort products by Customer Review
    Given user launches Amazon application
    When user searches for "laptop"
    And user sorts products by "Customer Review"
    Then products should be sorted accordingly

  Scenario: Verify sorting reflects correctly in product list
    Given user launches Amazon application
    When user searches for "laptop"
    And user sorts products
    Then sorting should reflect correctly

  # ---------------- Product Details ----------------

  Scenario: Navigate to product details page
    Given user launches Amazon application
    When user searches for "laptop"
    And user opens a product
    Then product details page should be displayed

  Scenario: Verify product title is displayed
    Given user launches Amazon application
    When user opens a product
    Then product title should be displayed

  Scenario: Verify product price is displayed
    Given user launches Amazon application
    When user opens a product
    Then product price should be displayed

  Scenario: Verify product images are displayed
    Given user launches Amazon application
    When user opens a product
    Then product images should be displayed

  Scenario: Verify product description section is visible
    Given user launches Amazon application
    When user opens a product
    Then product description section should be visible

  # ---------------- Cart Module ----------------

  Scenario: Add product to cart
    Given user launches Amazon application
    When user searches for "laptop"
    And user opens a product
    And user adds product to cart
    Then product should be added to cart

  Scenario: Verify product added to cart successfully
    Given user launches Amazon application
    When user adds product to cart
    Then cart count should be updated

  Scenario: Remove product from cart
    Given user launches Amazon application
    When user removes product from cart
    Then product should be removed from cart

  Scenario: Verify cart is empty after removal
    Given user launches Amazon application
    When user removes product from cart
    Then cart should be empty

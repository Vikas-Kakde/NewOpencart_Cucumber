Feature: Products

  Background: Below are the common steps for each scenario
    Given User Launch Chrome browser
    When User opens URL "http://admin-demo.nopcommerce.com/login"
    And User enters Email as "admin@yourstore.com" and Password as "admin"
    And Click on Login


  @sanity
  Scenario: Add new product
    Then User click on Catalog
    Then Click on Products
    Then  click on Add new button of product
    Then User can view Add new product page
    When User enter product info
    When click on Save button of product
    Then User can view product confirmation message "The new product has been added successfully."
    And Close browser
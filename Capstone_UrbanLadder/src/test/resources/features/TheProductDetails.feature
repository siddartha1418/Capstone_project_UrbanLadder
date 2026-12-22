@productDetails
Feature: Product Details Page

  Background: 
     Given User selects product and click 
    
  Scenario: Validate product details are displayed correctly
    Then Product title should be Validated
    Then Product description should be Validated
    Then Product price should be Validated

  Scenario: Add product to wishlist and cart
    When User adds the product to the wishlist
    Then Product should be added to the wishlist
    And User click on product from th wishlist
    When User adds the product to the cart
    Then Product should be added to the cart

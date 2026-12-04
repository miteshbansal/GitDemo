Feature: Place the order for Products

  @PlaceOrder
  Scenario Outline: Search Experience for product search in both home and Offers page

    Given User is on GreenCart Landing page
    When User searched with short name <Name> and extracted actual name of the product
    And Add "3" items of the selected product to the cart
    Then User proceeds to checkout and validate the <Name> items in checkout page
    And verify user has ability to enter promo code and place the order

    Examples:
      | Name |
      | tom  |
      | broc |
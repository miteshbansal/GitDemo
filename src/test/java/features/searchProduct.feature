Feature: Search and Place the order for Products

  @OffersPage
  Scenario Outline: Search Experience for product search in both home and Offers page

    Given User is on GreenCart Landing page
    When User searched with short name <Name> and extracted actual name of the product
    Then User searched for same shortname <Name> in offers page to check if product exist
    And validate product name in offers page matches with Landing Page

    Examples:
      | Name |
      | tom  |
      | john |
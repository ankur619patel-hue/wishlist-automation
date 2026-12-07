Feature: Wishlist to cart validation

  Scenario: Shopper moves wishlist books to the cart and validates subtotal and coupon
    Given I register a new user with a unique email
    Then the registration should be successful
    When I search for products containing "Book"
    And I add 2 books to the wishlist
    Then the wishlist should contain 2 products
    When I move all wishlist products to the cart
    Then the cart should contain the 2 selected books
    When I update the quantity of the first product to 2
    Then the cart subtotal should match the calculated total
    When I apply an invalid coupon code "INVALID123"
    Then the coupon error message should be displayed
    When I log out
    Then I should be logged out successfully
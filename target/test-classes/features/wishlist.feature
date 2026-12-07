@wishlist
Feature: Wishlist management

  Scenario: Add two books to the wishlist
    Given I register a new user with a unique email
    Then the registration should be successful
    When I search for products containing "Book"
    And I add 2 books to the wishlist
    Then the wishlist should contain 2 products
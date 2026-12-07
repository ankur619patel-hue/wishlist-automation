@registration
Feature: User registration

  Scenario: Register a new user with a unique email
    Given I register a new user with a unique email
    Then the registration should be successful
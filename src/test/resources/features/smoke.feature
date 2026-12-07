Feature: Smoke check

  Scenario: Open the demo web shop
    Given I open the demo web shop
    Then the page title should be "Demo Web Shop"
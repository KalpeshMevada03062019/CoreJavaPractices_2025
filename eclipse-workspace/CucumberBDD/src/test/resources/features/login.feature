Feature: Login to Profile

  Scenario: User should be login with valid credential
    Given User is on login page
    When User enters username and password
    And User clicks on login button
    Then User should be on landing page
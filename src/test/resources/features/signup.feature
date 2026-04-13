Feature: Signup

  Scenario: Login with correct credentials
    Given Navigatre to url
    When Enter the password <Password>
    And click on next button
    Then User should land on home page
    Examples:
|Password|
|Vai|
|Sony|
|FFFF|
Feature: Login Feature

Scenario Outline: Login with multiple users
  Given user is on login page
  When user enters username "<username>" and password "<password>"
  And clicks login button
  Then user should be logged in

Examples:
  | username | password |
  | user1    | pass1    |
  | user2    | pass2    |
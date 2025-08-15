Feature: Login Functionality

Background:
  Given user should be on login page

  Scenario: Valid Login
When user enters the valid credentials
And click on login button
Then user should be navigated to home page
And user can see the logout link

  Scenario: Invalid Login
    When user enters the invalid credentials
    And click on login button
    Then user should be navigated to login page
    And user can see the error message

  @maitreyee
  Scenario: Invalid_Login_TC01
    When user enters the invalid credentials
    And click on login button
    Then user should be navigated to login page
    And user can see the error message


  Scenario: Valid_Login_TC02
    When user enters the valid credentials
    And click on login button
    Then user should be navigated to home page
    And user can see the logout link

  Scenario Outline: Invalid Login with different data set
    When user enters the invalid credentials as username "<userid>" and password "<password>"
    And click on login button
    Then user should be navigated to login page
    And user can see the error message
    Examples:
    |userid | password |
    |admin1 | pwd1     |
    |admin2 | pwd2     |
    |admin3 | pwd3     |

  Scenario: Invalid Login
    When user enters the invalid credentials "<uid>", "<pwd>" and click on login button
    |uid | pwd |
    |ad1 | pd1 |
    |ad2 | pd2 |
    |ad3 | pd3 |
    Then user should be navigated to login page
    And user can see the error message

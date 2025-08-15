Feature: Lead Functionality

  Background:
    Given user should be on home page

  @maitreyee
  Scenario: Invalid_Login_TC01
    When user click on new lead link
    Then user should be navigated to create lead page
    When user enters lastname and company and click on save buttton
    Then lead should be created successfullycmd
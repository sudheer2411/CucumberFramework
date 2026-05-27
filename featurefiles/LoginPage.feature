
Feature: Verify registration Page
  
Scenario: Validate registation with different data
    Given User should open chrome browser
    And open the webpage with valid url
    And user should click on registerNewMembershipLink
    When when user add valid name
    And when user add valid mobile
    And when user add valid Email
    And when user add valid Password
    And click on sign in button
    Then user registred succesfull message should be visible.
    And close the browser
 
Scenario Outline: Validate login functionality
      Given User should open chrome browser
      And open the webpage with valid url
      When user input "<username>" and input "<password>"
      And click on login button
      Then verify the "<title>" after clicking on login
      And close the browser  

      Examples:
       |username        | password | title      |
       |sudhir@gmail.com|sgdshghg46|Log in      |
       |kiran@gmail.com |123456    |Dashboard   |
       |                |          |Dashboard   |
       
       
       
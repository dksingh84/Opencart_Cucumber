Feature: Login with valid credentials

  #@sanity @Regression
  #Scenario: Successful login with valid credentials
  #Given The user navigates to login page
  #When User enters email as "deepak.ranchi244@gmail.com" and password as "Atd@54321"
  #And User click on Login button
  #Then User should be redirected to the Account page
  @regression
  Scenario Outline: Login Data Driven
    Given The user navigates to login page
    When User enters email as "<email>"  and password as "<password>"
    And User click on Login button
    Then User should be redirected to the Account page

    Examples: 
      | email                        | password   |
      | deepak.ranchi244@gmail.com   | Atd@54321 |
      #| deepakht.ranchi244@gmail.com | test1234   |

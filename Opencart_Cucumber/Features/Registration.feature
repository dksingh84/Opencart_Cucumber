Feature: Account Registration

  @Regression
  Scenario: Successful Account Registration
    Given the user navigates to Register Account page
    When the user enters the details into below fields
      | firstName | dipake     |
      | lastName  | keneddy    |
      | telephone | 9876531204 |
      | password  | test@222   |
    And the user select Privacy Policy
    And the user clicks on Continue button
    Then user account should get created successfully

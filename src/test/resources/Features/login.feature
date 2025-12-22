@regression
Feature: OrangeHRM Login Functionality

 @login @smoke @validLogin
  Scenario: User logs in with valid credentials
    Given user is on the login page
    When user enters username "Admin" and password "admin123"
    And clicks on login button
    Then user should be logged in successfully

  @invalidLogin
  Scenario: Login fails with incorrect password
    Given user is on the login page
    When user enters username "Admin" and password "wrongpass"
    And clicks on login button
    Then an error message "Invalid credentials" should be displayed

  @invalidLogin
  Scenario: Login fails when fields are empty
    Given user is on the login page
    When user enters username "" and password ""
    And clicks on login button
    Then an error message "Required" should be displayed

  @dataDriven
  Scenario Outline: Login attempts with multiple sets of credentials
    Given user is on the login page
    When user enters username "<username>" and password "<password>"
    And clicks on login button
    Then error message "<message>" should appear

    Examples:
      | username | password     | message           |
      | Admin    | wrong123     | Invalid credentials |
      | wrong    | admin123     | Invalid credentials |
      |          | admin123     | Required           |
      | Admin    |              | Required           |
      |          |              | Required           |

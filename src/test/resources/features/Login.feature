Feature: Login on SauceDemo
  As a registered customer
  I want to log in to the Sauce Demo store
  So that I can access the product catalog

  Scenario: Successful login with valid credentials
    Given Pedro is on the SauceDemo login page
    When he logs in with username "standard_user" and password "secret_sauce"
    Then he should see the product catalog

  Scenario: Failed login with locked out user
    Given Pedro is on the SauceDemo login page
    When he logs in with username "locked_out_user" and password "secret_sauce"
    Then he should see the error message "Epic sadface: Sorry, this user has been locked out."

  Scenario Outline: Login attempts with invalid credentials
    Given Pedro is on the SauceDemo login page
    When he logs in with username "<username>" and password "<password>"
    Then he should see the error message "<expectedError>"

    Examples:
      | username      | password       | expectedError                                                             |
      | invalid_user  | secret_sauce   | Epic sadface: Username and password do not match any user in this service |
      | standard_user | wrong_password | Epic sadface: Username and password do not match any user in this service |
      |               | secret_sauce   | Epic sadface: Username is required                                        |
      | standard_user |                | Epic sadface: Password is required                                        |

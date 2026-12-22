@registrationAndLogin
Feature: New User Register and Login
  As a new user
  I Register and Login with my details
  To use the urban ladder website

	@Register
  Scenario: Successful User Registration
    Given user navigates to the signUp page at the profile icon
    When the user enters with correct email "user1444@gmail.com" and valid password "User@1432"
    And clicks on the Sign Up button
 #   Then the user should be successfully logged in
          
  @changePassword
  Scenario: Edit account settings with new password
    Given user navigates to profile under profile icon
    And clicks on the edit button and change password
    When the user enters below details 
      | Name      | Number     | newPassword   |
      | User1     | 9876543210 | User@1433   |
    And User click on update
    Then user gets this "Account updated" prompt as success

    
    @login
  Scenario: Login with Valid credentials
    When the user enters "<email>" and "<password>" to login
    And click the login button
    Then the user should see the "My Account" prompt page 

    Examples: 
      | email                     | password   |
      | user1444@gmail.com        | User@1433  | 
Feature: User Signin
  As a user
  I want to signin to the application
  So that I can access my account

  Scenario: Successful signin to Rahul Shetty Academy and select iPhone X
    Given User navigates to the signin page
    When User enters signin username "rahulshettyacademy"
    And User enters signin password "Learning@830$3mK2"
    And User clicks the signin button
    #Then User should be successfully signed in
    #And User clicks on iPhone X product
    And User adds iPhone X to cart
    And User proceeds to checkout





@VerifyHomePage
Feature: Verifying the Home Page

Background: Navigate to Website using Webdriver
   Given User navigate to browser Page
Scenario: Verify the sections of the Home Page
 
  Then User see for Top Offers Section
   And User Should See for Best Sellers Section
   Then User shoud see for the Search Bar for products
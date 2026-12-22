@searchFunctionality
Feature: Search functionality on Urban Ladder

  Background:
    Given User click on search option

  Scenario Outline: Search for a product and apply filters
    When User searches for "<Product>"
    And User applies "<Filter>" filter
    And User sorts by "<SortOrder>" 
    When user tries to filter by "Ratings" under Filters
		But the user sees the filter section is not available
    Then Relevant products should be displayed

  Examples:
    | Product      | Filter        | SortOrder          | 
    | Sofa         | New Arrivals  | Price: Low to High | 
    

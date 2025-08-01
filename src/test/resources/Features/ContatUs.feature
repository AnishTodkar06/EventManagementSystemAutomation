Feature: Contact Us Form Functionality

  
    

  Scenario: Contact Us with valid data 
    Given I open the contact us page
    When I filled all fields with valid data 
    Then I click on Send Message button
    And I should see a confirmation message 
    

  Scenario: Contact Us with invalid email 
    Given I open the contact us page
    When I entered invalid email 
    Then I click on Send Message button
    And I should see a validation error message 
    
    
    
   Scenario: Contact Us with valid name 
    Given I open the contact us page
    When I entered valid name  
    Then I click on Send Message button
    And I should see a confirmation message 
   
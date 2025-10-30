Feature: LabCorp Careers Job Search and verification

  Scenario: Search for a job and verify job details then apply and verify Apply page
    Given I open the LabCorp homepage
    When I navigate to Careers
    And I search for "QA Test Automation Developer"
    And I open the first matching job
    Then the job title should contain "QA Test Automation Developer"
    And the job location should be displayed
    And the job id should be displayed
    And I should see "Selenium" mentioned in the required skills section
    And I click Apply Now and verify apply page contains job details
    And I return to job search

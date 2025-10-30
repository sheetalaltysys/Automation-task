package com.ui.steps;
import com.hooks.Hooks;
import com.pages.*;
import io.cucumber.java.en.*;
import org.junit.Assert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.pages.CareersPage;

import java.time.Duration;

public class LabCorpStep {

    private WebDriver driver = Hooks.driver;
    private HomePage home;
    private CareersPage careers;
    private JobSearchPage jobSearch;
    private JobDetailsPage jobDetails;

   
    private final Duration TIMEOUT = Duration.ofSeconds(15);

    @Given("I open the LabCorp homepage")
    public void i_open_the_labcorp_homepage() {
        driver.get("https://www.labcorp.com");
        home = new HomePage(driver);
        waitForPageLoad();
    }

    @When("I navigate to Careers")
    public void i_navigate_to_careers() {
        home.clickCareers();
        waitForPageLoad();
        careers = new CareersPage(driver);

    }

    @When("I search for {string}")
    public void i_search_for(String jobSearchText) {
        jobSearch = new JobSearchPage(driver);
        careers.searchJob(jobSearchText);
        waitForPageLoad();
    }

    @When("I open the first matching job")
    public void i_open_the_first_matching_job() {
        jobSearch.openFirstResult();
        waitForPageLoad();
        jobDetails = new JobDetailsPage(driver);
    }

    @Then("the job title should contain {string}")
    public void the_job_title_should_contain(String expectedTitleFragment) {
        String title = jobDetails.getJobTitle();
        Assert.assertNotNull("Job title was null (page may not have loaded correctly).", title);
        Assert.assertTrue(
            "Job title did not contain expected text. Expected fragment: '" + expectedTitleFragment + "'. Found: '" + title + "'",
            title.toLowerCase().contains(expectedTitleFragment.toLowerCase())
        );
    }

    @Then("the job location should be displayed")
    public void the_job_location_should_be_displayed() {
        String loc = jobDetails.getJobLocation();
        Assert.assertNotNull("Job location returned null. Locator may be incorrect.", loc);
        Assert.assertFalse("Job location is empty.", loc.trim().isEmpty());
    }

    @Then("the job id should be displayed")
    public void the_job_id_should_be_displayed() {
        String jobId = jobDetails.getJobIdText();
        Assert.assertNotNull("Job ID text returned null. Locator may be incorrect.", jobId);
        Assert.assertFalse("Job ID text is empty.", jobId.trim().isEmpty());
    }

    @Then("I should see {string} mentioned in the required skills section")
    public void i_should_see_mentioned_in_the_required_skills_section(String expectedSkill) {
        boolean contains;
        try {
            contains = jobDetails.pageContainsText(expectedSkill);
        } catch (Exception e) {
            throw new AssertionError("Failed to search job page for text '" + expectedSkill + "'. Reason: " + e.getMessage(), e);
        }
        Assert.assertTrue("Expected skill text not found on job page: " + expectedSkill, contains);
    }

    @Then("I click Apply Now and verify apply page contains job details")
    public void i_click_apply_now_and_verify_apply_page_contains_job_details() {
        
        String titleBefore = safeGet(() -> jobDetails.getJobTitle(), "job title");
        String locBefore = safeGet(() -> jobDetails.getJobLocation(), "job location");
        String idBefore = safeGet(() -> jobDetails.getJobIdText(), "job id");

        jobDetails.clickApplyNow();
        waitForPageLoad();

        String pageSource = driver.getPageSource();

        Assert.assertTrue(
            "Apply page does not contain job title. Expected to find: '" + titleBefore + "'",
            pageSource.contains(titleBefore)
        );
        Assert.assertTrue(
            "Apply page does not contain job location. Expected to find: '" + locBefore + "'",
            pageSource.contains(locBefore)
        );
        Assert.assertTrue(
            "Apply page does not contain job id. Expected to find: '" + idBefore + "'",
            pageSource.contains(idBefore)
        );
    }

    @Then("I return to job search")
    public void i_return_to_job_search() {
        driver.navigate().back();
        waitForPageLoad();
    }

 
    private void waitForPageLoad() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, TIMEOUT);
            ExpectedCondition<Boolean> expectation = drv ->
                ((JavascriptExecutor) drv).executeScript("return document.readyState").toString().equals("complete");
            wait.until(expectation);
        } catch (Exception e) {
            System.err.println("Warning: waitForPageLoad failed or timed out: " + e.getMessage());
        }
    }

  
    private String safeGet(SupplierWithException<String> supplier, String fieldName) {
        try {
            String val = supplier.get();
            if (val == null) {
                throw new AssertionError("Expected " + fieldName + " but got null.");
            }
            return val;
        } catch (Exception e) {
            throw new AssertionError("Failed to obtain " + fieldName + ". Reason: " + e.getMessage(), e);
        }
    }

    @FunctionalInterface
    private interface SupplierWithException<T> {
        T get() throws Exception;
    }
}

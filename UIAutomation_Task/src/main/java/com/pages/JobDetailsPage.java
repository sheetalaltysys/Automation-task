package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class JobDetailsPage extends BasePage {

    
    private By jobTitleByXPath = By.xpath("//h1"); 
    private By jobLocationByCss = By.cssSelector(".job-location, .location"); 
    private By jobIdByText = By.xpath("//*[contains(text(),'Job ID') or contains(text(),'Requisition')]");
    private By applyNowByCss = By.cssSelector("a[href*='apply'], button.apply-now");

    public JobDetailsPage(WebDriver driver) {
        super(driver);
    }

    public String getJobTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(jobTitleByXPath)).getText().trim();
    }

    public String getJobLocation() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(jobLocationByCss)).getText().trim();
        } catch (Exception e) {
           
            return driver.findElement(By.xpath("//*[contains(@class,'location') or contains(@class,'job-location')]")).getText().trim();
        }
    }

    public String getJobIdText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(jobIdByText)).getText().trim();
    }

    public boolean pageContainsText(String text) {
        return driver.getPageSource().contains(text);
    }

    public void clickApplyNow() {
        wait.until(ExpectedConditions.elementToBeClickable(applyNowByCss)).click();
    }
}

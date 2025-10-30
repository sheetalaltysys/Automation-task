package com.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class CareersPage {

    private WebDriver driver;
    private WebDriverWait wait;

  
    public CareersPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void searchJob(String term) {
        try {
            WebElement input = wait.until(d -> d.findElement(By.name("search")));
            input.clear();
            input.sendKeys(term);
            input.sendKeys(Keys.ENTER);
        } catch (Exception e) {
            List<WebElement> inputs = driver.findElements(By.tagName("input"));
            if (!inputs.isEmpty()) {
                inputs.get(0).sendKeys(term + Keys.ENTER);
            }
        }
    }

    public void openFirstResult() {
        WebElement first = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href,'/careers') or contains(@href,'/job/')]")));
        first.click();
    }

    public String getJobTitle() {
        try {
            return wait.until(d -> d.findElement(By.tagName("h1"))).getText();
        } catch (Exception e) {
            return "";
        }
    }

    public String getJobLocation() {
        try {
            return driver.findElement(
                    By.xpath("//*[contains(text(),'Location')]/following::span[1]")).getText();
        } catch (Exception e) {
            return "";
        }
    }

    public String getJobId() {
        try {
            return driver.findElement(
                    By.xpath("//*[contains(text(),'Job ID') or contains(text(),'Requisition')]/following::span[1]")).getText();
        } catch (Exception e) {
            return "";
        }
    }

    public boolean containsText(String snippet) {
        return driver.getPageSource().contains(snippet);
    }

    public void clickApplyNow() {
        WebElement apply = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(.,'Apply') or contains(@id,'apply')]")));
        apply.click();
    }

    public void returnToJobSearch() {
        try {
            WebElement back = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//a[contains(.,'Return') or contains(.,'Back')]")));
            back.click();
        } catch (Exception e) {
            driver.navigate().back();
        }
    }
}

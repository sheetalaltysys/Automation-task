package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CareersPage extends BasePage {

    private By searchInputByXpath = By.xpath("//input[contains(@placeholder,'Search') or contains(@id,'search')]");
    private By searchButtonByCss = By.cssSelector("button[type='submit']");

    public CareersPage(WebDriver driver) {
        super(driver);
    }

    public void searchJob(String keyword) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchInputByXpath)).sendKeys(keyword);
        wait.until(ExpectedConditions.elementToBeClickable(searchButtonByCss)).click();
    }
}

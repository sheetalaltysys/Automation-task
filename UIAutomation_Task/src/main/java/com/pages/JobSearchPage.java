package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class JobSearchPage extends BasePage {

    
    private By firstResultByCss = By.cssSelector("a[href*='/careers/']");

    public JobSearchPage(WebDriver driver) {
        super(driver);
    }

    public void openFirstResult() {
        WebElement first = wait.until(ExpectedConditions.elementToBeClickable(firstResultByCss));
        first.click();
    }
}

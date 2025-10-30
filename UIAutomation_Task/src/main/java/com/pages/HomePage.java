package com.pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomePage extends BasePage {

    private By careersLinkByCss = By.cssSelector("a[href*='careers']"); 
    private By cookieAcceptButton = By.id("onetrust-accept-btn-handler");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void acceptCookiesIfPresent() {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(cookieAcceptButton));
            WebElement btn = driver.findElement(cookieAcceptButton);
            if (btn.isDisplayed()) {
                btn.click();
            }
        } catch (Exception e) {
        }
    }

    public void clickCareers() {
        wait.until(ExpectedConditions.elementToBeClickable(careersLinkByCss)).click();
    }
}

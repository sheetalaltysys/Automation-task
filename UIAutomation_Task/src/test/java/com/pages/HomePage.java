package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class HomePage {

    private WebDriver driver;
    private WebDriverWait wait;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void open() {
        driver.get("https://www.labcorp.com");
    }

    public void clickCareers() {
        try {
            WebElement careers = wait.until(d -> d.findElement(By.linkText("Careers")));
            careers.click();
            return;
        } catch (Exception ignored) { }
        WebElement careers = wait.until(d -> d.findElement(By.xpath("//a[contains(@href,'careers')]")));
        careers.click();
    }
}

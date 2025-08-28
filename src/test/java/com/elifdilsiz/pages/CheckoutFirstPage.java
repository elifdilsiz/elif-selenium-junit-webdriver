package com.elifdilsiz.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

public class CheckoutFirstPage {
    private final WebDriver driver;

    private final By firstName   = By.id("first-name");
    private final By lastName    = By.id("last-name");
    private final By postal      = By.id("postal-code");
    private final By continueBtn = By.id("continue");

    public CheckoutFirstPage(WebDriver driver) {
        this.driver = driver;
        new WebDriverWait(driver, java.time.Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(firstName));
    }

    public CheckoutSecondPage fillInfoAndContinue(String f, String l, String p) {
        driver.findElement(firstName).clear();
        driver.findElement(firstName).sendKeys(f);

        driver.findElement(lastName).clear();
        driver.findElement(lastName).sendKeys(l);

        driver.findElement(postal).clear();
        driver.findElement(postal).sendKeys(p);

        driver.findElement(continueBtn).click();
        return new CheckoutSecondPage(driver);
    }
}

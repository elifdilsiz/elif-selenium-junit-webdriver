package com.elifdilsiz.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

public class CheckoutSecondPage {
    private final WebDriver driver;
    private final By finishBtn = By.id("finish");

    public CheckoutSecondPage(WebDriver driver) {
        this.driver = driver;
        new WebDriverWait(driver, java.time.Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(finishBtn));
    }

    public CheckoutLastPage clickFinish() {
        driver.findElement(finishBtn).click();
        return new CheckoutLastPage(driver);
    }
}

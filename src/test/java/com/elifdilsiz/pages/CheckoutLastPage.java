package com.elifdilsiz.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

public class CheckoutLastPage {
    private final WebDriver driver;
    private final By completeHeader = By.cssSelector(".complete-header");

    public CheckoutLastPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getCompleteMessage() {
        WebElement header = new WebDriverWait(driver, java.time.Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(completeHeader));
        return header.getText().trim();
    }
}

package com.elifdilsiz.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasketPage {
    private final WebDriver driver;
    private final By title = By.cssSelector("span.title");
    private final By checkoutBtn = By.id("checkout");

    public BasketPage(WebDriver driver) {
        this.driver = driver;
        new WebDriverWait(driver, java.time.Duration.ofSeconds(10))
                .until(ExpectedConditions.textToBePresentInElementLocated(title, "Your Cart"));
    }

    public CheckoutFirstPage clickCheckout() {
        driver.findElement(checkoutBtn).click();
        return new CheckoutFirstPage(driver);
    }
}

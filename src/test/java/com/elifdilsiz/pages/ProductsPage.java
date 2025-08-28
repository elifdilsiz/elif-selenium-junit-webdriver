package com.elifdilsiz.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

public class ProductsPage {
    private final WebDriver driver;

    private final By firstAddBtn = By.cssSelector(".inventory_item:first-of-type button");
    private final By cartIcon   = By.id("shopping_cart_container");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        new WebDriverWait(driver, java.time.Duration.ofSeconds(10))
                .until(ExpectedConditions.textToBePresentInElementLocated(By.cssSelector("span.title"), "Products"));
    }

    public ProductsPage addFirstProduct() {
        driver.findElement(firstAddBtn).click();
        return this;
    }

    public BasketPage goToBasket() {
        driver.findElement(cartIcon).click();
        return new BasketPage(driver);
    }
}

package com.elifdilsiz.tests;

import com.elifdilsiz.base.BaseTest;
import com.elifdilsiz.pages.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class CheckoutLastPageTests extends BaseTest {

    @Test
    void should_complete_order() {
        assertTrue(
                new LoginPage(driver)
                        .login("standard_user", "secret_sauce")
                        .addFirstProduct()
                        .goToBasket()
                        .clickCheckout()
                        .fillInfoAndContinue("Elif", "Dilsiz", "34000")
                        .clickFinish()
                        .getCompleteMessage()
                        .toLowerCase()
                        .contains("thank you for your order")
        );
    }
}

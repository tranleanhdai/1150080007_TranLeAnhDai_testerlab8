package com.lab8.tests;

import com.lab8.core.BaseTest;
import com.lab8.pages.CartPage;
import com.lab8.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {
    private CartPage cartPage;

    @BeforeMethod(alwaysRun = true)
    public void loginFirst() {
        LoginPage loginPage = new LoginPage(driver, wait);
        loginPage.open(baseUrl);
        loginPage.login("standard_user", "secret_sauce");
        cartPage = new CartPage(driver, wait);
    }

    @Test(groups = {"smoke", "regression"}, description = "Them 1 san pham vao gio")
    public void testAddOneItemToCart() {
        cartPage.addBackpack();
        cartPage.goToCart();
        Assert.assertEquals(cartPage.getItemCount(), 1, "So luong san pham trong gio phai la 1!");
    }

    @Test(groups = {"regression"}, description = "Them 2 san pham vao gio")
    public void testAddTwoItemsToCart() {
        cartPage.addBackpack();
        cartPage.addBikeLight();
        cartPage.goToCart();
        Assert.assertEquals(cartPage.getItemCount(), 2, "So luong san pham trong gio phai la 2!");
    }
}

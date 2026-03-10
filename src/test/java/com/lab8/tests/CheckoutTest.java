package com.lab8.tests;

import com.lab8.core.BaseTest;
import com.lab8.pages.LoginPage;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {
    @BeforeMethod(alwaysRun = true)
    public void prepareCart() {
        LoginPage loginPage = new LoginPage(driver, wait);
        loginPage.open(baseUrl);
        loginPage.login("standard_user", "secret_sauce");
        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        driver.findElement(By.className("shopping_cart_link")).click();
        driver.findElement(By.id("checkout")).click();
    }

    @Test(groups = {"smoke", "regression"}, description = "Checkout thong tin hop le")
    public void testCheckoutWithValidInfo() {
        driver.findElement(By.id("first-name")).sendKeys("An");
        driver.findElement(By.id("last-name")).sendKeys("Nguyen");
        driver.findElement(By.id("postal-code")).sendKeys("700000");
        driver.findElement(By.id("continue")).click();
        Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-two"), "Khong chuyen sang buoc xac nhan checkout!");
    }

    @Test(groups = {"regression"}, description = "Checkout thieu postal code")
    public void testCheckoutMissingPostalCode() {
        driver.findElement(By.id("first-name")).sendKeys("An");
        driver.findElement(By.id("last-name")).sendKeys("Nguyen");
        driver.findElement(By.id("continue")).click();
        String error = driver.findElement(By.cssSelector("h3[data-test='error']")).getText();
        Assert.assertTrue(error.contains("Postal Code is required"), "Thong bao thieu postal code khong dung!");
    }
}

package com.lab8.tests;

import com.lab8.core.BaseTest;
import com.lab8.pages.LoginPage;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Feature("Bai 1 - Dang nhap SauceDemo")
public class LoginTest extends BaseTest {
    private LoginPage loginPage;

    @BeforeMethod(alwaysRun = true)
    public void openLoginPage() {
        loginPage = new LoginPage(driver, wait);
        loginPage.open(baseUrl);
    }

    @Test(groups = {"smoke", "regression"}, description = "Dang nhap hop le")
    @Story("Login success")
    public void testLoginSuccess() {
        loginPage.login("standard_user", "secret_sauce");
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"), "Dang nhap thanh cong nhung khong chuyen den inventory!");
    }

    @Test(groups = {"regression"}, description = "Sai mat khau")
    public void testLoginWrongPassword() {
        loginPage.login("standard_user", "wrong_password");
        Assert.assertTrue(loginPage.getErrorText().contains("Username and password do not match"), "Thong bao sai mat khau khong dung!");
    }

    @Test(groups = {"regression"}, description = "Bo trong username")
    public void testLoginEmptyUsername() {
        loginPage.login("", "secret_sauce");
        Assert.assertTrue(loginPage.getErrorText().contains("Username is required"), "Thong bao username trong khong dung!");
    }

    @Test(groups = {"regression"}, description = "Bo trong password")
    public void testLoginEmptyPassword() {
        loginPage.login("standard_user", "");
        Assert.assertTrue(loginPage.getErrorText().contains("Password is required"), "Thong bao password trong khong dung!");
    }

    @Test(groups = {"sanity", "regression"}, description = "Tai khoan bi khoa")
    public void testLoginLockedUser() {
        loginPage.login("locked_out_user", "secret_sauce");
        Assert.assertTrue(loginPage.getErrorText().contains("Sorry, this user has been locked out"), "Thong bao user bi khoa khong dung!");
    }
}

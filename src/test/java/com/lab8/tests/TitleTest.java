package com.lab8.tests;

import com.lab8.core.BaseTest;
import com.lab8.pages.LoginPage;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.Test;

@Feature("Bai 1 - Selenium co ban")
public class TitleTest extends BaseTest {

    @Test(groups = {"smoke", "regression"}, description = "Kiem thu tieu de trang chu")
    @Story("Kiem tra title")
    @Description("Mo saucedemo va kiem tra title phai la Swag Labs")
    @Severity(SeverityLevel.CRITICAL)
    public void testTitle() {
        driver.get(baseUrl);
        Assert.assertEquals(driver.getTitle(), "Swag Labs", "Tieu de trang khong dung!");
    }

    @Test(groups = {"smoke", "regression"}, description = "Kiem thu URL trang chu")
    public void testUrl() {
        driver.get(baseUrl);
        Assert.assertTrue(driver.getCurrentUrl().contains("saucedemo"), "URL khong hop le!");
    }

    @Test(groups = {"regression"}, description = "Kiem thu page source")
    public void testPageSourceContainsLoginButton() {
        driver.get(baseUrl);
        Assert.assertTrue(driver.getPageSource().contains("login-button"), "Page source khong chua login-button!");
    }

    @Test(groups = {"regression"}, description = "Kiem thu form dang nhap hien thi")
    public void testLoginFormDisplayed() {
        LoginPage loginPage = new LoginPage(driver, wait);
        loginPage.open(baseUrl);
        Assert.assertTrue(loginPage.isLoginFormDisplayed(), "Form dang nhap khong hien thi!");
    }
}

package com.lab8.tests;

import com.lab8.core.BaseTest;
import com.lab8.pages.TextBoxPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TextBoxWhiteBoxTest extends BaseTest {
    private TextBoxPage textBoxPage;

    @BeforeMethod(alwaysRun = true)
    public void openTextBox() {
        textBoxPage = new TextBoxPage(driver, wait);
        textBoxPage.open();
    }

    @Test(groups = {"regression"}, description = "Du lieu hop le")
    public void testValidData() {
        textBoxPage.fillAndSubmit("Nguyen Van A", "a@gmail.com", "HCM", "Can Tho");
        Assert.assertTrue(textBoxPage.isOutputDisplayed(), "Ket qua output phai hien thi voi du lieu hop le!");
    }

    @Test(groups = {"regression"}, description = "Email sai dinh dang")
    public void testInvalidEmail() {
        textBoxPage.fillAndSubmit("Nguyen Van A", "abc", "HCM", "Can Tho");
        Assert.assertTrue(textBoxPage.getEmailClass().contains("field-error"), "Email sai dinh dang phai co class field-error!");
    }

    @Test(groups = {"regression"}, description = "Name rong")
    public void testEmptyName() {
        textBoxPage.fillAndSubmit("", "a@gmail.com", "HCM", "Can Tho");
        Assert.assertTrue(textBoxPage.isOutputDisplayed(), "DemoQA van cho submit khi name rong, output phai hien thi!");
    }
}

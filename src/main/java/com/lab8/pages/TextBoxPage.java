package com.lab8.pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TextBoxPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    @FindBy(id = "userName")
    private WebElement nameField;

    @FindBy(id = "userEmail")
    private WebElement emailField;

    @FindBy(id = "currentAddress")
    private WebElement currentAddressField;

    @FindBy(id = "permanentAddress")
    private WebElement permanentAddressField;

    @FindBy(id = "submit")
    private WebElement submitButton;

    @FindBy(id = "output")
    private WebElement outputSection;

    public TextBoxPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
        PageFactory.initElements(driver, this);
    }

    public void open() {
        driver.get("https://demoqa.com/text-box");
        wait.until(ExpectedConditions.visibilityOf(nameField));
    }

    public void fillAndSubmit(String name, String email, String currentAddress, String permanentAddress) {
        nameField.clear();
        nameField.sendKeys(name == null ? "" : name);
        emailField.clear();
        emailField.sendKeys(email == null ? "" : email);
        currentAddressField.clear();
        currentAddressField.sendKeys(currentAddress == null ? "" : currentAddress);
        permanentAddressField.clear();
        permanentAddressField.sendKeys(permanentAddress == null ? "" : permanentAddress);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", submitButton);
        submitButton.click();
    }

    public boolean isOutputDisplayed() {
        return outputSection.isDisplayed();
    }

    public String getEmailClass() {
        return emailField.getAttribute("class");
    }
}

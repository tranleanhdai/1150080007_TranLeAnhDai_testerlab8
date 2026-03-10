package com.lab8.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By addBackpack = By.id("add-to-cart-sauce-labs-backpack");
    private final By addBikeLight = By.id("add-to-cart-sauce-labs-bike-light");
    private final By cartLink = By.className("shopping_cart_link");
    private final By cartItems = By.className("cart_item");

    public CartPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void addBackpack() {
        wait.until(ExpectedConditions.elementToBeClickable(addBackpack)).click();
    }

    public void addBikeLight() {
        wait.until(ExpectedConditions.elementToBeClickable(addBikeLight)).click();
    }

    public void goToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cartLink)).click();
    }

    public int getItemCount() {
        return driver.findElements(cartItems).size();
    }
}

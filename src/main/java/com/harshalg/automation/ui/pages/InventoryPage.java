package com.harshalg.automation.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class InventoryPage extends BasePage {

    @FindBy(css = ".title")
    private WebElement pageTitle;

    @FindBy(css = ".shopping_cart_badge")
    private WebElement cartBadge;

    @FindBy(css = ".shopping_cart_link")
    private WebElement cartLink;

    public String getTitle() {
        return textOf(pageTitle);
    }

    public void addItemToCart(String itemName) {
        String slug = slugify(itemName);
        click(driver.findElement(By.cssSelector("[data-test='add-to-cart-" + slug + "']")));
    }

    public void removeItemFromCart(String itemName) {
        String slug = slugify(itemName);
        click(driver.findElement(By.cssSelector("[data-test='remove-" + slug + "']")));
    }

    public String getCartBadgeCount() {
        if (isDisplayed(cartBadge)) {
            return cartBadge.getText();
        }
        return null;
    }

    public boolean isCartBadgeVisible() {
        return isDisplayed(cartBadge);
    }

    public void navigateToCart() {
        click(cartLink);
    }

    private String slugify(String name) {
        return name.toLowerCase().replaceAll("\\s+", "-");
    }
}

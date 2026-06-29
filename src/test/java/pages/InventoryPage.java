package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage {
    private WebDriver driver;

    // Locators
    private By addToCartBackpack = By.id("add-to-cart-sauce-labs-backpack");
    private By cartBadge = By.className("shopping_cart_link");
    private By pageTitle = By.className("title");

    // Constructor
    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }

    // Actions
    public void addBackpackToCart() {
    	
        driver.findElement(addToCartBackpack).click();
    }

    public String getCartItemCount() {
        return driver.findElement(cartBadge).getText();
    }
    
    public String getPageTitle() {
        return driver.findElement(pageTitle).getText();
    }
}
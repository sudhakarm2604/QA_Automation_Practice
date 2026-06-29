package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;

public class InventoryTest extends BaseTest {

    @Test
    public void addItemToCartTest() {
        // 1. Setup: User must be logged in first
        getDriver().get("https://www.saucedemo.com/");
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.loginAs("standard_user", "secret_sauce");
        
        // 2. Action: Initialize Inventory page and add item
        InventoryPage inventoryPage = new InventoryPage(getDriver());
        
        // Verify we are actually on the products page
        Assert.assertEquals(inventoryPage.getPageTitle(), "Products");
        
        // Add the backpack to the cart
        inventoryPage.addBackpackToCart();
        
        // 3. Assertion: Verify the cart badge updates to '1'
        Assert.assertEquals(inventoryPage.getCartItemCount(), "1", "Cart item count is incorrect!");
    }
}
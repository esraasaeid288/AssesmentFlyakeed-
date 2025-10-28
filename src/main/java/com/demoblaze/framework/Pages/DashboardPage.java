package com.demoblaze.framework.Pages;

import com.demoblaze.framework.Utils.WaitUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;


public class DashboardPage {

    private WebDriver driver;
    private WaitUtil waitUtil;

    // Locators
    private By welcomeUserLabel = By.id("nameofuser");
    private By logoutLink = By.id("logout2");
    private By categoryPhones = By.xpath("//a[text()='Phones']");
    private By categoryLaptops = By.xpath("//a[text()='Laptops']");
    private By categoryMonitors = By.xpath("//a[text()='Monitors']");
    private By productList = By.cssSelector("#tbodyid .card-title a");

    // Constructor
    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        this.waitUtil = new WaitUtil(driver, 10);
    }

    //  Verify that the user is logged in successfully
    public boolean isUserLoggedIn(String expectedUsername) {
        WebElement userLabel = waitUtil.waitForVisibility(welcomeUserLabel);
        return userLabel.getText().contains(expectedUsername);
    }

    //  Navigate to a category and wait for products
    public void navigateToCategory(String categoryName) {
        switch (categoryName.toLowerCase()) {
            case "phones":
                waitUtil.waitForClickability(categoryPhones).click();
                break;
            case "laptops":
                waitUtil.waitForClickability(categoryLaptops).click();
                break;
            case "monitors":
                waitUtil.waitForClickability(categoryMonitors).click();
                break;
            default:
                throw new IllegalArgumentException("Invalid category: " + categoryName);
        }
        waitUtil.waitForVisibility(productList);
    }

    // Click on a product by its name
    public void selectProduct(String productName) {
        List<WebElement> products = driver.findElements(productList);
        for (WebElement product : products) {
            if (product.getText().trim().equalsIgnoreCase(productName.trim())) {
                product.click();
                return;
            }
        }
        throw new RuntimeException("Product not found: " + productName);
    }

    //  Logout
    public void logout() {
        waitUtil.waitForClickability(logoutLink).click();
    }
}

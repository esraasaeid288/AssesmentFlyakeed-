package com.demoblaze.framework.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import com.demoblaze.framework.Utils.WaitUtil;
import java.util.List;

public class CartPage {

    private WebDriver driver;
    private WaitUtil waitUtil;

    //  Locators
    private By cartRows = By.cssSelector("#tbodyid tr");
    private By productNames = By.cssSelector("#tbodyid tr td:nth-child(2)");
    private By deleteButtons = By.xpath("//a[text()='Delete']");
    private By placeOrderButton = By.xpath("//button[text()='Place Order']");

    //  Constructor
    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.waitUtil = new WaitUtil(driver, 10);
    }

    //  Verify if a product exists in the cart
    public boolean isProductInCart(String productName) {
        List<WebElement> items = driver.findElements(productNames);
        return items.stream().anyMatch(item -> item.getText().trim().equalsIgnoreCase(productName.trim()));
    }

    //  Delete a specific product from the cart
    public void deleteProduct(String productName) {
        By rowByName = By.xpath("//*[@id='tbodyid']/tr[td[2][normalize-space()='" + productName + "']]");
        WebElement row = waitUtil.waitForVisibility(rowByName); // wait until the row exists
        WebElement deleteLink = row.findElement(By.xpath(".//a[text()='Delete']"));
        deleteLink.click();
        waitUtil.waitForInvisibility(row);
    }

    //  Check if cart is empty
    public boolean isCartEmpty() {
        return driver.findElements(cartRows).isEmpty();
    }

    //  Click “Place Order”
    public void clickPlaceOrder() {
        waitUtil.waitForClickability(placeOrderButton).click();
    }
}

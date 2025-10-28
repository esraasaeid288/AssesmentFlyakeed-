package com.demoblaze.framework.Pages;

import com.demoblaze.framework.Utils.WaitUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductDetailsPage {

    private WebDriver driver;
    private WaitUtil wait;
    // locators
    private By productName = By.cssSelector(".name");
    private By addToCartBtn = By.xpath("//a[text()='Add to cart']");
    // open  product  details
    public ProductDetailsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtil(driver, 10);
    }

    public String getProductName() {
        return wait.waitForVisibility(productName).getText().trim();
    }
    //  add product to the cart
    public void addToCartAndAcceptAlert() {
        wait.waitForVisibility(productName); // ensure details page loaded
        wait.waitForClickability(addToCartBtn).click();
        wait.waitForAlert();
        driver.switchTo().alert().accept();
    }
}

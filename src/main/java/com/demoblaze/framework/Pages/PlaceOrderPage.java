package com.demoblaze.framework.Pages;

import com.demoblaze.framework.Utils.WaitUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class PlaceOrderPage {

    private WebDriver driver;
    private WaitUtil wait;

    // Locators
    private By name    = By.id("name");
    private By country = By.id("country");
    private By city    = By.id("city");
    private By card    = By.id("card");
    private By month   = By.id("month");
    private By year    = By.id("year");
    private By purchaseBtn = By.xpath("//button[text()='Purchase']");
    private By closeBtn    = By.xpath("//div[@id='orderModal']//button[text()='Close']");
    private By confirmTitle = By.cssSelector(".sweet-alert h2");
    private By confirmBody  = By.cssSelector(".sweet-alert p");
    private By okBtn        = By.cssSelector(".sweet-alert .confirm");

    public PlaceOrderPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtil(driver, 10);
    }
    //to fill order form
    public void fillOrderForm(String fullName, String countryVal, String cityVal,
                              String creditCard, String monthVal, String yearVal) {

        WebElement nameEl = wait.waitForVisibility(name);
        nameEl.clear(); nameEl.sendKeys(fullName);

        WebElement countryEl = driver.findElement(country);
        countryEl.clear(); countryEl.sendKeys(countryVal);

        WebElement cityEl = driver.findElement(city);
        cityEl.clear(); cityEl.sendKeys(cityVal);

        WebElement cardEl = driver.findElement(card);
        cardEl.clear(); cardEl.sendKeys(creditCard);

        WebElement monthEl = driver.findElement(month);
        monthEl.clear(); monthEl.sendKeys(monthVal);

        WebElement yearEl = driver.findElement(year);
        yearEl.clear(); yearEl.sendKeys(yearVal);
    }
 // verify confirmation and submit
    public String submitAndGetConfirmationText() {
        wait.waitForClickability(purchaseBtn).click();
        WebElement title = wait.waitForVisibility(confirmTitle);
        WebElement body  = wait.waitForVisibility(confirmBody);
        return title.getText().trim() + "\n" + body.getText().trim();
    }

    public void confirmOk() {
        wait.waitForClickability(okBtn).click();
    }

    public void closeModal() {
        wait.waitForClickability(closeBtn).click();
    }
}

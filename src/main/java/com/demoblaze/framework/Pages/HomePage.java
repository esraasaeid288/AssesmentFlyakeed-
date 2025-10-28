package com.demoblaze.framework.Pages;

import com.demoblaze.framework.Utils.WaitUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    private WebDriver driver;
    private WaitUtil wait;

    private By homeLink = By.id("nava");
    private By cartLink = By.id("cartur");
    private By loginNav = By.id("login2");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtil(driver, 10);
    }

    public void goHome() {
        wait.waitForClickability(homeLink).click();
    }

    public void openCart() {
        wait.waitForClickability(cartLink).click();
    }

    public void openLoginModal() {
        wait.waitForClickability(loginNav).click();
    }
}

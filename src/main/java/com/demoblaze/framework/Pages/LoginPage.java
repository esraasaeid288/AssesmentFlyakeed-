package com.demoblaze.framework.Pages;

import com.demoblaze.framework.Utils.WaitUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {

    private WebDriver driver;
    private WaitUtil wait;

    //  Locators
    private By loginButtonNav = By.id("login2");
    private By usernameField = By.id("loginusername");
    private By passwordField = By.id("loginpassword");
    private By loginSubmitBtn = By.xpath("//button[text()='Log in']");
    private By welcomeText = By.id("nameofuser");

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtil(driver, 15); // ⏱ Slightly longer default wait
    }

    //  Open login
    public void openLoginModal() {
        driver.findElement(loginButtonNav).click();
        wait.waitForVisibility(usernameField);
    }

    //  Enter username
    public void enterUsername(String username) {
        driver.findElement(usernameField).clear();
        driver.findElement(usernameField).sendKeys(username);
    }

    // Enter password
    public void enterPassword(String password) {
        driver.findElement(passwordField).clear();
        driver.findElement(passwordField).sendKeys(password);
    }

    // Click login button
    public void clickLoginButton() {
        driver.findElement(loginSubmitBtn).click();
    }

    //  Full login flow
    public void login(String username, String password) {
        openLoginModal();
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();

        //  Wait  seconds for result (success or alert)
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    // flag for login success
    public boolean isLoginSuccessful() {
        try {
            WebElement welcomeMsg = wait.waitForVisibility(welcomeText);
            return welcomeMsg != null && welcomeMsg.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // flag for invalid login
    public boolean isLoginFailed() {
        try {
            wait.waitForAlert();
            String alertText = driver.switchTo().alert().getText();
            driver.switchTo().alert().accept();
            System.out.println("Alert Text: " + alertText);
            return alertText.toLowerCase().contains("wrong");
        } catch (Exception e) {
            return false;
        }
    }

}

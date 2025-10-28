package Tests;

import Base.BaseTest;
import com.demoblaze.framework.Pages.*;
import com.demoblaze.framework.Utils.JsonDataReader;
import com.demoblaze.framework.Utils.WaitUtil;
import org.json.JSONArray;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import io.qameta.allure.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.Duration;

public class OrderTests extends BaseTest {

    @DataProvider(name = "orderData")
    public Object[][] orderData() throws Exception {
        String content = new String(Files.readAllBytes(Paths.get("TestData/orderData.json"))); // adjust path if needed
        JSONArray arr = new JSONArray(content);
        Object[][] data = new Object[arr.length()][6];
        for (int i = 0; i < arr.length(); i++) {
            JSONObject o = arr.getJSONObject(i);
            data[i][0] = o.getString("name");
            data[i][1] = o.getString("country");
            data[i][2] = o.getString("city");
            data[i][3] = o.getString("creditCard");
            data[i][4] = o.getString("month");
            data[i][5] = o.getString("year");
        }
        return data;
    }

    @Test(dataProvider = "orderData")
    public void placeOrderFullScenario(String fullName, String country, String city,
                               String creditCard, String month, String year) {


        WaitUtil waitUtil = new WaitUtil(driver, 10);

        LoginPage login = new LoginPage(driver);
        DashboardPage dashboard = new DashboardPage(driver);
        ProductDetailsPage product = new ProductDetailsPage(driver);
        HomePage home = new HomePage(driver);
        CartPage cart = new CartPage(driver);
        PlaceOrderPage order = new PlaceOrderPage(driver);

        // Precondition Login
        JSONObject creds = JsonDataReader.getJsonObject("TestData/loginData.json", 0);
        login.login(creds.getString("username"), creds.getString("password"));
        Assert.assertTrue(login.isLoginSuccessful(), " Login failed");

        // 1) Add product to cart
        dashboard.navigateToCategory("Laptops");
        dashboard.selectProduct("Sony vaio i5");
        waitUtil.waitForVisibility(By.cssSelector(".name"));
        product.addToCartAndAcceptAlert();

        // 2) Open Cart
        home.openCart();
        new WebDriverWait(driver, Duration.ofSeconds(8))
                .until(d -> cart.isProductInCart("Sony vaio i5"));
        Assert.assertTrue(cart.isProductInCart("Sony vaio i5"),
                "Product not exist in the cart ");

        // 3) Place order with JSON data
        cart.clickPlaceOrder();
        order.fillOrderForm(fullName, country, city, creditCard, month, year);

        // 4) Confirm
        String confirmation = order.submitAndGetConfirmationText();
        Assert.assertTrue(confirmation.contains("Thank you for your purchase!"),
                "Expected success message. Actual:\n" + confirmation);
        Assert.assertTrue(confirmation.contains("Name: " + fullName), " Name missing in confirmation");
        Assert.assertTrue(confirmation.toUpperCase().contains("USD"), " Amount should be in USD");

        // 5) Close confirmation
        order.confirmOk();
    }
    @Test
    public void placeOrder_shouldValidateMissingCreditCard() {

        WaitUtil waitUtil = new WaitUtil(driver, 10);
        LoginPage login = new LoginPage(driver);
        DashboardPage dashboard = new DashboardPage(driver);
        ProductDetailsPage product = new ProductDetailsPage(driver);
        HomePage home = new HomePage(driver);
        CartPage cart = new CartPage(driver);
        PlaceOrderPage order = new PlaceOrderPage(driver);
        org.json.JSONObject creds = com.demoblaze.framework.Utils.JsonDataReader.getJsonObject("TestData/loginData.json", 0);
        login.login(creds.getString("username"), creds.getString("password"));
        org.testng.Assert.assertTrue(login.isLoginSuccessful(), "Login failed");
        dashboard.navigateToCategory("Laptops");
        dashboard.selectProduct("Sony vaio i5");
        waitUtil.waitForVisibility(org.openqa.selenium.By.cssSelector(".name"));
        product.addToCartAndAcceptAlert();
        home.openCart();
        new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(8))
                .until(d -> cart.isProductInCart("Sony vaio i5"));
        org.testng.Assert.assertTrue(cart.isProductInCart("Sony vaio i5"),
                " Precondition: product not in cart.");

        cart.clickPlaceOrder();

        org.json.JSONObject orderData = com.demoblaze.framework.Utils.JsonDataReader
                .getJsonObject("TestData/orderData.json", 0);

        driver.findElement(org.openqa.selenium.By.id("name")).clear();
        driver.findElement(org.openqa.selenium.By.id("name")).sendKeys(orderData.getString("name"));

        driver.findElement(org.openqa.selenium.By.id("country")).clear();
        driver.findElement(org.openqa.selenium.By.id("country")).sendKeys(orderData.getString("country"));
        driver.findElement(org.openqa.selenium.By.id("city")).clear();
        driver.findElement(org.openqa.selenium.By.id("city")).sendKeys(orderData.getString("city"));
        driver.findElement(org.openqa.selenium.By.id("month")).clear();
        driver.findElement(org.openqa.selenium.By.id("month")).sendKeys(orderData.getString("month"));
        driver.findElement(org.openqa.selenium.By.id("year")).clear();
        driver.findElement(org.openqa.selenium.By.id("year")).sendKeys(orderData.getString("year"));
        driver.findElement(org.openqa.selenium.By.id("card")).clear();
        driver.findElement(org.openqa.selenium.By.xpath("//button[text()='Purchase']")).click();

        waitUtil.waitForAlert();
        String alertText = driver.switchTo().alert().getText();
        driver.switchTo().alert().accept();
        org.testng.Assert.assertTrue(alertText.toLowerCase().contains("please fill out"),
                " Expected validation alert. Got: " + alertText);
    }

}

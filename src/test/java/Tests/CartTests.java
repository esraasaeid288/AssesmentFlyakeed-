package Tests;

import com.demoblaze.framework.Pages.LoginPage;
import com.demoblaze.framework.Pages.DashboardPage;
import com.demoblaze.framework.Pages.CartPage;
import com.demoblaze.framework.Pages.PlaceOrderPage;
import com.demoblaze.framework.Pages.HomePage;
import com.demoblaze.framework.Pages.ProductDetailsPage;
import com.demoblaze.framework.Utils.WaitUtil;
import com.demoblaze.framework.Utils.JsonDataReader;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;
import io.qameta.allure.*;

import java.time.Duration;

public class CartTests {

    private WebDriver driver;
    private LoginPage loginPage;
    private DashboardPage dashboardPage;
    private CartPage cartPage;
    private PlaceOrderPage placeOrderPage;
    private HomePage homePage;
    private ProductDetailsPage productDetailsPage;
    private WaitUtil waitUtil;

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get("https://www.demoblaze.com/");

        loginPage = new LoginPage(driver);
        dashboardPage = new DashboardPage(driver);
        cartPage = new CartPage(driver);
        placeOrderPage = new PlaceOrderPage(driver);
        homePage = new HomePage(driver);
        productDetailsPage = new ProductDetailsPage(driver);
        waitUtil = new WaitUtil(driver, 10);
    }

    @Test
    public void verifyUserCanAddProductToCart() {
        String loginPath = "testdata/loginData.json";
        JSONObject loginData = JsonDataReader.getJsonObject(loginPath, 0);

        String username = loginData.getString("username");
        String password = loginData.getString("password");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(username, password);
        Assert.assertTrue(loginPage.isLoginSuccessful(), " Login failed, cannot continue.");

        dashboardPage.navigateToCategory("Phones");
        dashboardPage.selectProduct("Samsung galaxy s6");

        waitUtil.waitForVisibility(By.cssSelector(".name"));

        // Add to cart
        By addToCartButton = By.xpath("//a[text()='Add to cart']");
        waitUtil.waitForClickability(addToCartButton).click();

        // Handle  confirmation
        waitUtil.waitForAlert();
        driver.switchTo().alert().accept();

        // Go to Cart page
        homePage.openCart();

        new WebDriverWait(driver, Duration.ofSeconds(8))
                .until(d -> cartPage.isProductInCart("Samsung galaxy s6"));

        Assert.assertTrue(cartPage.isProductInCart("Samsung galaxy s6"),
                "Product not found in the cart!");
    }

    @Test
    public void verifyUserCanRemoveProductFromCart() {
        loginPage.login("EsraaSaeid", "P@$sw0rd");
        Assert.assertTrue(loginPage.isLoginSuccessful(), "Login failed, cannot continue.");

        dashboardPage.navigateToCategory("Phones");
        dashboardPage.selectProduct("Samsung galaxy s6");
        waitUtil.waitForVisibility(By.cssSelector(".name"));

        waitUtil.waitForClickability(By.xpath("//a[text()='Add to cart']")).click();
        waitUtil.waitForAlert();
        driver.switchTo().alert().accept();

        homePage.openCart();

        new WebDriverWait(driver, Duration.ofSeconds(8))
                .until(d -> cartPage.isProductInCart("Samsung galaxy s6"));
        Assert.assertTrue(cartPage.isProductInCart("Samsung galaxy s6"),
                " product not added to cart.");

        // delete the item
        cartPage.deleteProduct("Samsung galaxy s6");

        //product no longer in cart
        Assert.assertFalse(cartPage.isProductInCart("Samsung galaxy s6"),
                "Product should be removed from the cart!");
    }

    @Test
    public void verifyUserCanPlaceOrder() {
        String orderPath = "TestData/orderData.json";
        JSONObject order = JsonDataReader.getJsonObject(orderPath, 0);

        String fullName   = order.getString("name");
        String country    = order.getString("country");
        String city       = order.getString("city");
        String creditCard = order.getString("creditCard");
        String month      = order.getString("month");
        String year       = order.getString("year");
        loginPage.login("EsraaSaeid", "P@$sw0rd");
        Assert.assertTrue(loginPage.isLoginSuccessful(), " Login failed, cannot continue.");
        dashboardPage.navigateToCategory("Laptops");
        dashboardPage.selectProduct("Sony vaio i5");
        waitUtil.waitForVisibility(By.cssSelector(".name"));
        waitUtil.waitForClickability(By.xpath("//a[text()='Add to cart']")).click();
        waitUtil.waitForAlert();
        driver.switchTo().alert().accept();

        // verify item exist
        homePage.openCart();
        new WebDriverWait(driver, Duration.ofSeconds(8))
                .until(d -> cartPage.isProductInCart("Sony vaio i5"));
        Assert.assertTrue(cartPage.isProductInCart("Sony vaio i5"),
                "product should be in the cart before placing order.");

        // Place Order
        cartPage.clickPlaceOrder();
        placeOrderPage.fillOrderForm(fullName, country, city, creditCard, month, year);
        //  validate confirmation
        String confirmation = placeOrderPage.submitAndGetConfirmationText();
        Assert.assertTrue(confirmation.contains("Thank you for your purchase!"),
                "Expected success message. Actual:\n" + confirmation);
        Assert.assertTrue(confirmation.contains("Name: " + fullName),
                " Confirmation should include the customer's name.");
        Assert.assertTrue(confirmation.toUpperCase().contains("USD"),
                " Amount should be displayed in USD.");
        placeOrderPage.confirmOk();
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}

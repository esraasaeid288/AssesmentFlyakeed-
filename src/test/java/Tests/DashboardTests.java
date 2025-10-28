package Tests;

import Base.BaseTest;
import com.demoblaze.framework.Pages.DashboardPage;
import com.demoblaze.framework.Pages.HomePage;
import com.demoblaze.framework.Pages.LoginPage;
import com.demoblaze.framework.Utils.JsonDataReader;
import com.demoblaze.framework.Utils.WaitUtil;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import io.qameta.allure.*;

public class DashboardTests extends BaseTest {

    private LoginPage loginPage;
    private DashboardPage dashboardPage;
    private HomePage homePage;
    private WaitUtil waitUtil;

    @BeforeMethod
    public void pagesInit() {
        loginPage = new LoginPage(driver);
        dashboardPage = new DashboardPage(driver);
        homePage = new HomePage(driver);
        waitUtil = new WaitUtil(driver, 10);
    }

    @Test
    public void verifyWelcomeAfterLogin() {
        String loginPath = "TestData/loginData.json";
        JSONObject creds = JsonDataReader.getJsonObject(loginPath, 0);
        String username = creds.getString("username");
        String password = creds.getString("password");

        // Login
        loginPage.login(username, password);
        Assert.assertTrue(loginPage.isLoginSuccessful(), " Login failed.");

        // Verify if welcome with username displayed or not
        Assert.assertTrue(dashboardPage.isUserLoggedIn(username),
                "Welcome label does not contain expected username.");
    }

    @Test
    public void verifyCategoryFiltersShowProducts() {
        dashboardPage.navigateToCategory("Phones");
        waitUtil.waitForVisibility(By.cssSelector("#tbodyid .card-title a"));
        int phonesCount = driver.findElements(By.cssSelector("#tbodyid .card-title a")).size();
        Assert.assertTrue(phonesCount > 0, " Phones category empty");

        dashboardPage.navigateToCategory("Laptops");
        waitUtil.waitForVisibility(By.cssSelector("#tbodyid .card-title a"));
        int laptopsCount = driver.findElements(By.cssSelector("#tbodyid .card-title a")).size();
        Assert.assertTrue(laptopsCount > 0, " Laptops category empty.");

        dashboardPage.navigateToCategory("Monitors");
        waitUtil.waitForVisibility(By.cssSelector("#tbodyid .card-title a"));
        int monitorsCount = driver.findElements(By.cssSelector("#tbodyid .card-title a")).size();
        Assert.assertTrue(monitorsCount > 0, "Monitors category empty.");
    }

    @Test
    public void verifyOpenProductNavigatesToDetails() {
        // open phone product
        String category = "Phones";
        String productName = "Samsung galaxy s6";

        dashboardPage.navigateToCategory(category);
        dashboardPage.selectProduct(productName);

        // product page header
        By detailsHeader = By.cssSelector(".name");
        String actualTitle = waitUtil.waitForVisibility(detailsHeader).getText().trim();

        Assert.assertTrue(actualTitle.equalsIgnoreCase(productName),
                " Wrong product page opened. Expected: " + productName + ", Actual: " + actualTitle);
    }

    @Test
    public void verifyLogoutWorks() {
        String loginPath = "TestData/loginData.json";
        JSONObject creds = JsonDataReader.getJsonObject(loginPath, 0);

        // Login steps
        loginPage.login(creds.getString("username"), creds.getString("password"));
        Assert.assertTrue(loginPage.isLoginSuccessful(), " Login failed before logout test case.");

        // Logout steps
        dashboardPage.logout();

        // Assert logged-out if login button visible
        By loginNav = By.id("login2");
        Assert.assertTrue(waitUtil.waitForVisibility(loginNav).isDisplayed(),
                " Logout  faild  (login button not visible).");
    }
}

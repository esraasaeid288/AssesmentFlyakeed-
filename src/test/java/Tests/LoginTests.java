package Tests;


import Base.BaseTest;
import com.demoblaze.framework.Pages.LoginPage;
import com.demoblaze.framework.Utils.JsonDataReader;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import io.qameta.allure.*;
public class LoginTests extends BaseTest {
    private static final Logger log = LoggerFactory.getLogger(LoginTests.class);
    @Test
    public void testValidLogin() {
        String loginPath = "testdata/loginData.json";
        JSONObject loginData = JsonDataReader.getJsonObject(loginPath, 0);

        String username = loginData.getString("username");
        String password = loginData.getString("password");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(username, password);

        Assert.assertTrue(loginPage.isLoginSuccessful(), " Valid login failed!");
    }

    @Test
    public void testInvalidLogin() {

        log.info("Starting test: verifyUserCanLogin");

        String loginPath = "testdata/loginData.json";
        JSONObject loginData = JsonDataReader.getJsonObject(loginPath, 1);

        String username = loginData.getString("username");
        String password = loginData.getString("password");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(username, password);

        Assert.assertTrue(loginPage.isLoginFailed(), " Invalid login should fail but didn’t!");
    }
}

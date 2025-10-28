package Base;

import com.demoblaze.framework.Utils.ConfigReader;
import com.demoblaze.framework.Utils.ScreenshotUtil;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

public class BaseTest {

    protected WebDriver driver;
    protected WebDriverWait wait;

    private static final Logger log = LoggerFactory.getLogger(BaseTest.class);

    public WebDriver getDriver() {
        return driver;
    }
    @BeforeMethod
    public void setUp() {
        String browser = ConfigReader.get("browser").toLowerCase();
        String baseUrl = ConfigReader.get("baseUrl");
        int implicit = Integer.parseInt(ConfigReader.get("implicitWait"));
        int explicit = Integer.parseInt(ConfigReader.get("explicitWait"));

        log.info("Starting test with browser='{}', baseUrl='{}'", browser, baseUrl);

        //  Initialize browser using WebDriverManager
        switch (browser) {
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                driver = new FirefoxDriver();
                break;
            case "edge":
                WebDriverManager.edgedriver().setup();
                driver = new EdgeDriver();
                break;
            default:
                WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver();
                break;
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicit));

        //  Create explicit wait
        wait = new WebDriverWait(driver, Duration.ofSeconds(explicit));

        // Navigate to base URL
        driver.get(baseUrl);
        log.info("Navigated to {}", baseUrl);
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        try {
            // Capture screenshot if test failed
            String flag = ConfigReader.get("screenshotsOnFail");
            boolean screenshotsOnFail = (flag == null || flag.isEmpty() || flag.equalsIgnoreCase("true"));

            if (screenshotsOnFail && result.getStatus() == ITestResult.FAILURE) {
                log.warn("Test FAILED: {} — capturing screenshot", result.getName());
                ScreenshotUtil.capture(driver, result.getName());
            };

            if (screenshotsOnFail && result.getStatus() == ITestResult.FAILURE) {
                log.warn("Test FAILED: {} — capturing screenshot", result.getName());
                ScreenshotUtil.capture(driver, result.getName());
            } else if (result.getStatus() == ITestResult.SUCCESS) {
                log.info("Test PASSED: {}", result.getName());
            } else if (result.getStatus() == ITestResult.SKIP) {
                log.info("Test SKIPPED: {}", result.getName());
            }
        } catch (Exception e) {
            log.error("Screenshot capture failed: {}", e.getMessage(), e);
        } finally {
            if (driver != null) {
                log.info("Quitting WebDriver");
                driver.quit();
            }
        }
    }
}

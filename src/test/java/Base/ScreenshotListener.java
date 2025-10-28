package Base;


import com.demoblaze.framework.Utils.ScreenshotUtil;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ScreenshotListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        Object instance = result.getInstance();
        if (!(instance instanceof BaseTest)) return;

        BaseTest base = (BaseTest) instance;
        WebDriver driver = base.getDriver();
        if (driver == null) return;

        ScreenshotUtil.capture(driver, result.getMethod().getMethodName());
    }
}

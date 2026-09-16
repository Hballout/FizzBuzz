package listeners;
import base.BaseTest; import io.qameta.allure.Allure; import org.openqa.selenium.OutputType; import org.openqa.selenium.TakesScreenshot; import org.openqa.selenium.WebDriver; import org.testng.IExecutionListener; import org.testng.ITestListener; import org.testng.ITestResult; import utils.AllureEnvironment;
import java.io.ByteArrayInputStream;
public class AllureTestListener implements ITestListener, IExecutionListener {
    @Override
    public void onExecutionStart() {
        AllureEnvironment.createEnvironmentFile();
        System.out.println("TEST EXECUTION STARTED");
    }
    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("TEST STARTED: "
                        + result.getMethod()
                        .getMethodName());
    }
    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("TEST PASSED: "
                        + result.getMethod()
                        .getMethodName());
    }
    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("TEST FAILED: "
                        + result.getMethod()
                        .getMethodName());
        Object testClass = result.getInstance();

        if (testClass instanceof BaseTest) {
            BaseTest baseTest = (BaseTest) testClass;
            WebDriver driver = baseTest.getDriver();
            if (driver != null) {
                byte[] screenshot = ((TakesScreenshot) driver)
                                .getScreenshotAs(OutputType.BYTES);
                Allure.addAttachment("Screenshot on Failure",
                        "image/png",
                        new ByteArrayInputStream(screenshot),
                        ".png");}}
    }
}
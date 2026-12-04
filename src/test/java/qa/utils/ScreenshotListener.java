package qa.utils;

import io.qameta.allure.Allure;
import io.qameta.allure.AttachmentOptions;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.IInvokedMethod;
import org.testng.IInvokedMethodListener;
import org.testng.ITestResult;
import qa.test.BaseTest;

import java.io.ByteArrayInputStream;

public class ScreenshotListener implements IInvokedMethodListener {

    @Override
    public void afterInvocation(IInvokedMethod method, ITestResult testResult) {
        if (!method.isTestMethod()) {
            return;
        }

        int status = testResult.getStatus();
        if ((status == ITestResult.SUCCESS || status == ITestResult.FAILURE)
                && testResult.getInstance() instanceof BaseTest baseTest) {
            WebDriver driver = baseTest.getDriver();
            if (driver instanceof TakesScreenshot takesScreenshot) {
                try {
                    String label = (status == ITestResult.SUCCESS) ? "Passed Screenshot" : "Failure Screenshot";
                    byte[] bytes = takesScreenshot.getScreenshotAs(OutputType.BYTES);
                    Allure.attachment(
                            label + " - " + testResult.getName(),
                            "image/jpeg",
                            new ByteArrayInputStream(bytes),
                            AttachmentOptions.withFileExtension("jpg")
                    );
                } catch (Exception ignored) {
                }
            }
        }
    }
}
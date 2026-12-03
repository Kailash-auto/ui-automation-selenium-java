package qa.test;

import io.qameta.allure.Allure;
import io.qameta.allure.AttachmentOptions;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.IInvokedMethod;
import org.testng.IInvokedMethodListener;
import org.testng.ITestResult;

import java.io.ByteArrayInputStream;

public class ScreenshotListener implements IInvokedMethodListener {

    @Override
    public void afterInvocation(IInvokedMethod method, ITestResult testResult) {
        if (!method.isTestMethod()) {
            return;
        }

        if (testResult.getStatus() == ITestResult.FAILURE && testResult.getInstance() instanceof BaseTest baseTest) {
            WebDriver driver = baseTest.getDriver();
            if (driver instanceof TakesScreenshot takesScreenshot) {
                try {
                    byte[] bytes = takesScreenshot.getScreenshotAs(OutputType.BYTES);
                    Allure.attachment(
                            "Failure Screenshot",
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
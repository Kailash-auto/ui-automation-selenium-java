package qa.test;

import io.qameta.allure.Allure;
import io.qameta.allure.AttachmentOptions;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import java.io.ByteArrayInputStream;
import java.io.IOException;

public class BaseTest {

    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    protected WebDriver getDriver() {
        return DRIVER.get();
    }

    @Parameters("browser")
    @BeforeMethod
    public void setUp(@Optional("firefox") String browser) {
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "false"));
        WebDriver webDriver;

        if ("firefox".equalsIgnoreCase(browser)) {
            FirefoxOptions options = new FirefoxOptions();
            if (headless) {
                options.addArguments("-headless");
            }
            webDriver = new FirefoxDriver(options);
        } else if ("chrome".equalsIgnoreCase(browser)) {
            ChromeOptions options = new ChromeOptions();
            if (headless) {
                options.addArguments("--headless=new");
                options.addArguments("--window-size=1920,1080");
            }
            webDriver = new ChromeDriver(options);
        } else {
            throw new IllegalArgumentException("Unsupported browser: " + browser);
        }

        webDriver.manage().window().maximize();
        DRIVER.set(webDriver);
    }

 /*   @AfterMethod
    public void tearDown(ITestResult result) throws IOException {
        WebDriver currentDriver = getDriver();
        try {
            if (result.getStatus() == ITestResult.FAILURE && currentDriver != null) {
                byte[] bytes = ((TakesScreenshot) currentDriver).getScreenshotAs(OutputType.BYTES);
                Allure.attachment(
                        "Failure Screenshot",
                        "image/jpeg",
                        new ByteArrayInputStream(bytes),
                        AttachmentOptions.withFileExtension("jpg")
                );
            }
        } finally {
            if (currentDriver != null) {
                currentDriver.quit();
            }
            DRIVER.remove();
        }
    }*/

    @AfterMethod
    public void tearDown() throws IOException {
        getDriver().quit();
    }

    }
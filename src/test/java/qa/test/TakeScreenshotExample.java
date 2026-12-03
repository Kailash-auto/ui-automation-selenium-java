/*
package qa.test;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.openqa.selenium.TakesScreenshot;
import org.apache.commons.io.FileUtils;


import java.io.File;
import java.io.IOException;
import java.nio.file.Path;

public class TakeScreenshotExample {
    WebDriver driver;
    @BeforeTest
    public void setUp() throws Exception {
        driver = new FirefoxDriver();
        driver.get("https://www.interviewbit.com");
        driver.manage().window().maximize();
        Thread.sleep(2000);
    }
    @AfterTest
    public void tearDown() throws Exception {
        driver.quit();
    }
    @Test
    public void test() throws IOException {

        String fileName = "Scr_" + System.currentTimeMillis() + ".jpg";

        // Capture the screenshot
        File scrFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        // Code for pasting screenshot to a user-specified location
        // Saves to <project-root>/src/test/resources/screenshots/<fileName>
        File destFile = Path.of("src", "test", "resources", "screenshots", fileName).toFile();

        // Ensures the screenshots folder exists before copying
        destFile.getParentFile().mkdirs();
        FileUtils.copyFile(scrFile,destFile);
    }
}
*/

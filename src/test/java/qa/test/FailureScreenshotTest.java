package qa.test;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;

import org.testng.Assert;
import org.testng.annotations.Test;
import qa.BusinessPage.LoginPage;
import qa.config.ConfigReader;

public class FailureScreenshotTest extends BaseTest {

    @Test
    @Severity(SeverityLevel.NORMAL)
    @Description("Intentionally fails after login to capture a screenshot on the inventory page")
    public void loginShouldFailOnWrongPageTitle() {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.openLoginPage(ConfigReader.getBaseUrl());
        loginPage.loginAs("standard_user", "secret_sauce");

        Assert.assertEquals(loginPage.getPageTitle(), "Dashboard");
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @Description("Intentionally fails on error text to capture a screenshot on the login error banner")
    public void lockedOutUserShouldFailOnWrongErrorText() {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.openLoginPage(ConfigReader.getBaseUrl());
        loginPage.loginAs("locked_out_user", "secret_sauce");

        Assert.assertTrue(
                loginPage.getErrorMessage().contains("Invalid credentials"),
                "Expected error text mismatch to trigger screenshot capture"
        );
    }
}
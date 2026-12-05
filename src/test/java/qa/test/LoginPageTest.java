package qa.test;

import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.testng.annotations.Test;
import qa.BusinessPage.LoginPage;
import qa.config.ConfigReader;
import qa.datasetup.LoginError;
import qa.datasetup.LoginTestData;
import qa.utils.AssertionHelper;

@Feature("Authentication")
@Story("User Login")
public class LoginPageTest extends BaseTest {

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verifies that a valid user can log in and lands on the expected page")
    public void verifyValidUserLogin() {
        LoginTestData testData = LoginTestData.findScenario("Valid user login");
        LoginPage loginPage = new LoginPage(getDriver());

        loginPage.openLoginPage(ConfigReader.getBaseUrl());
        loginPage.loginAs(testData.username(), testData.password());

        AssertionHelper.assertEquals(
                loginPage.getPageTitle(),
                testData.expectedTitle(),
                testData.scenario()
        );
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @Description("Verifies that a locked-out user sees the expected lock-out error message")
    public void verifyLockedOutUserLogin() {
        LoginTestData testData = LoginTestData.findScenario("Locked out user login");
        LoginPage loginPage = new LoginPage(getDriver());

        loginPage.openLoginPage(ConfigReader.getBaseUrl());
        loginPage.loginAs(testData.username(), testData.password());

        AssertionHelper.assertContains(
                loginPage.getErrorMessage(),
                LoginError.LOCKED_OUT.message(),
                testData.scenario()
        );
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @Description("Verifies that invalid credentials display the expected error message")
    public void verifyInvalidCredentialsLogin() {
        LoginTestData testData = LoginTestData.findScenario("Invalid credentials login");
        LoginPage loginPage = new LoginPage(getDriver());

        loginPage.openLoginPage(ConfigReader.getBaseUrl());
        loginPage.loginAs(testData.username(), testData.password());

        AssertionHelper.assertContains(
                loginPage.getErrorMessage(),
                LoginError.INVALID_CREDENTIALS.message(),
                testData.scenario()
        );
    }
}
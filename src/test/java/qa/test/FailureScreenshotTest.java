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
@Story("Failure Screenshot Verification")
public class FailureScreenshotTest extends BaseTest {

    @Test
    @Severity(SeverityLevel.NORMAL)
    @Description("Fails intentionally after login to verify failure screenshot capture on the target page")
    public void loginShouldFailOnWrongPageTitle() {
        LoginTestData testData = LoginTestData.findScenario("Valid user login");
        LoginPage loginPage = new LoginPage(getDriver());

        loginPage.openLoginPage(ConfigReader.getBaseUrl());
        loginPage.loginAs(testData.username(), testData.password());

        AssertionHelper.assertEquals(
                loginPage.getPageTitle(),
                LoginError.INVALID_CREDENTIALS.message(),
                testData.scenario()
        );
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @Description("Fails intentionally on error text to verify failure screenshot capture on the login error banner")
    public void lockedOutUserShouldFailOnWrongErrorText() {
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
}
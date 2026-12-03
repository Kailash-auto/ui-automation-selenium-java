package qa.test;

import qa.BusinessPage.LoginPage;
import qa.config.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginPageTest extends BaseTest{

    @Test
    public void validUserCanLogin() {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.openLoginPage(ConfigReader.getBaseUrl());
        loginPage.loginAs("standard_user", "secret_sauce");

        Assert.assertEquals(loginPage.getPageTitle(), "Products");
    }

    @Test
    public void lockedOutUserSeesError() throws InterruptedException {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.openLoginPage(ConfigReader.getBaseUrl());
        loginPage.loginAs("locked_out_user", "secret_sauce");

        Assert.assertTrue(
                loginPage.getErrorMessage().contains("Sorry, this user has been locked out"));

    }
}


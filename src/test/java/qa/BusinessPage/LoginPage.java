package qa.BusinessPage;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import qa.locators.LoginLocators;

import java.time.Duration;

public class LoginPage {

        private final WebDriver driver;
        private final WebDriverWait wait;

        public LoginPage(WebDriver driver) {
            this.driver = driver;
            this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        }

        @Step("Open login page: {url}")
        public void openLoginPage(String url) {
            driver.get(url);
        }

        @Step("Log in with username: {username}")
        public void loginAs(String username, String password) {
            wait.until(ExpectedConditions.visibilityOfElementLocated(LoginLocators.USERNAME_FIELD))
                    .sendKeys(username);
            driver.findElement(LoginLocators.PASSWORD_FIELD).sendKeys(password);
            driver.findElement(LoginLocators.LOGIN_BTN).click();
        }

        @Step("Read page title")
        public String getPageTitle() {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(LoginLocators.PRODUCTS_TITLE))
                    .getText();
        }

    @Step("Get login error message")
    public String getErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(LoginLocators.ERROR_TEXT))
                .getText();
    }
    }


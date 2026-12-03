package qa.locators;

import org.openqa.selenium.By;

public class LoginLocators {

    private LoginLocators() {
    }

    public static final By USERNAME_FIELD = By.id("user-name");
    public static final By PASSWORD_FIELD = By.id("password");
    public static final By LOGIN_BTN      = By.id("login-button");
    public static final By PRODUCTS_TITLE = By.className("title");
    public static final By ERROR_TEXT     = By.cssSelector("[data-test='error']");
}

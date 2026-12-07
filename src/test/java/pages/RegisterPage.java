package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utils.Config;

public class RegisterPage extends BasePage {

    private static final By REGISTER_LINK = By.cssSelector("a.ico-register");
    private static final By GENDER_MALE = By.id("gender-male");
    private static final By FIRST_NAME = By.id("FirstName");
    private static final By LAST_NAME = By.id("LastName");
    private static final By EMAIL = By.id("Email");
    private static final By PASSWORD = By.id("Password");
    private static final By CONFIRM_PASSWORD = By.id("ConfirmPassword");
    private static final By REGISTER_BUTTON = By.id("register-button");
    private static final By RESULT_MESSAGE = By.cssSelector("div.result");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get(Config.BASE_URL);
        click(REGISTER_LINK);
    }

    public void registerUser(String firstName, String lastName, String email, String password) {
        click(GENDER_MALE);
        type(FIRST_NAME, firstName);
        type(LAST_NAME, lastName);
        type(EMAIL, email);
        type(PASSWORD, password);
        type(CONFIRM_PASSWORD, password);
        click(REGISTER_BUTTON);
    }

    public String getRegistrationResult() {
        return getText(RESULT_MESSAGE);
    }
}
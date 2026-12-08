package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HeaderPage extends BasePage {

    private static final By LOGOUT_LINK = By.cssSelector("a.ico-logout");
    private static final By LOGIN_LINK = By.cssSelector("a.ico-login");

    public HeaderPage(WebDriver driver) {
        super(driver);
    }

    public void logout() {
        waitForNotificationToDisappear();
        click(LOGOUT_LINK);
    }

    public boolean isLoggedOut() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(LOGIN_LINK));
        return driver.findElements(LOGOUT_LINK).isEmpty();
    }
}
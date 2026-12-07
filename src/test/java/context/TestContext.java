package context;

import org.openqa.selenium.WebDriver;

public class TestContext {

    private WebDriver driver;
    private String email;

    public WebDriver getDriver() {
        return driver;
    }

    public void setDriver(WebDriver driver) {
        this.driver = driver;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
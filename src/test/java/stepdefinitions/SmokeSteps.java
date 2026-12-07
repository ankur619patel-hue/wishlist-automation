package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class SmokeSteps {

    private WebDriver driver;

    @Given("I open the demo web shop")
    public void openDemoWebShop() {
        driver = new ChromeDriver();
        driver.get("https://demowebshop.tricentis.com/");
    }

    @Then("the page title should be {string}")
    public void verifyPageTitle(String expectedTitle) {
        try {
            Assert.assertEquals(driver.getTitle(), expectedTitle);
        } finally {
            driver.quit();
        }
    }
}
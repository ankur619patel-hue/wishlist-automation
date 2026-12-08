package stepdefinitions;

import org.testng.Assert;

import context.TestContext;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.HeaderPage;

public class AccountSteps {

    private final HeaderPage headerPage;

    public AccountSteps(TestContext context) {
        this.headerPage = new HeaderPage(context.getDriver());
    }

    @When("I log out")
    public void logOut() {
        headerPage.logout();
    }

    @Then("I should be logged out successfully")
    public void verifyLoggedOut() {
        Assert.assertTrue(headerPage.isLoggedOut(), "User is still logged in after logout");
    }
}
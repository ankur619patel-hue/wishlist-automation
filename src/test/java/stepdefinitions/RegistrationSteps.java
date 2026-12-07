package stepdefinitions;

import org.testng.Assert;

import context.TestContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import pages.RegisterPage;
import utils.Config;
import utils.DataUtil;

public class RegistrationSteps {

    private static final String EXPECTED_SUCCESS_MESSAGE = "Your registration completed";

    private final TestContext context;
    private RegisterPage registerPage;

    public RegistrationSteps(TestContext context) {
        this.context = context;
    }

    @Given("I register a new user with a unique email")
    public void registerNewUser() {
        String email = DataUtil.uniqueEmail();
        context.setEmail(email);

        registerPage = new RegisterPage(context.getDriver());
        registerPage.open();
        registerPage.registerUser("Ankur", "Patel", email, Config.DEFAULT_PASSWORD);
    }

    @Then("the registration should be successful")
    public void verifyRegistration() {
        Assert.assertEquals(registerPage.getRegistrationResult(), EXPECTED_SUCCESS_MESSAGE,
                "Registration success message did not match");
    }
}
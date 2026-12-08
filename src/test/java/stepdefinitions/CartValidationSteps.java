package stepdefinitions;

import java.math.BigDecimal;

import org.testng.Assert;

import context.TestContext;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import models.Product;
import pages.CartPage;

public class CartValidationSteps {

    private static final String EXPECTED_COUPON_ERROR_FRAGMENT = "coupon";

    private final TestContext context;
    private final CartPage cartPage;

    public CartValidationSteps(TestContext context) {
        this.context = context;
        this.cartPage = new CartPage(context.getDriver());
    }

    @Then("the cart subtotal should match the calculated total")
    public void verifySubTotal() {
        BigDecimal expected = context.getCartProducts().stream()
                .map(Product::getLineTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal actual = cartPage.getDisplayedSubTotal();

        Assert.assertEquals(actual.compareTo(expected), 0,
                "Cart subtotal mismatch. Expected " + expected + " but page shows " + actual);
    }

    @When("I apply an invalid coupon code {string}")
    public void applyInvalidCoupon(String code) {
        cartPage.applyCoupon(code);
    }

    @Then("the coupon error message should be displayed")
    public void verifyCouponError() {
        String message = cartPage.getCouponMessage();
        Assert.assertTrue(message.toLowerCase().contains(EXPECTED_COUPON_ERROR_FRAGMENT),
                "Unexpected coupon message: " + message);
    }
}
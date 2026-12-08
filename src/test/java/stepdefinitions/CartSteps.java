package stepdefinitions;

import java.util.List;

import org.testng.Assert;

import context.TestContext;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import models.Product;
import pages.CartPage;
import pages.WishlistPage;

public class CartSteps {

    private final TestContext context;
    private final WishlistPage wishlistPage;
    private final CartPage cartPage;

    public CartSteps(TestContext context) {
        this.context = context;
        this.wishlistPage = new WishlistPage(context.getDriver());
        this.cartPage = new CartPage(context.getDriver());
    }

    @When("I move all wishlist products to the cart")
    public void moveWishlistProductsToCart() {
        wishlistPage.moveAllToCart();
    }

    @Then("the cart should contain the {int} selected books")
    public void verifyCartContents(int expectedCount) {
        List<String> cartNames = cartPage.getProductNames();

        Assert.assertEquals(cartNames.size(), expectedCount, "Unexpected number of products in cart");
        for (Product product : context.getSelectedProducts()) {
            Assert.assertTrue(cartNames.contains(product.getName()),
                    "Cart is missing product: " + product.getName());
        }
    }

    @When("I update the quantity of the first product to {int}")
    public void updateQuantityOfFirstProduct(int quantity) {
        String firstProductName = cartPage.getProductNames().get(0);
        Product product = context.getSelectedProducts().stream()
                .filter(p -> p.getName().equals(firstProductName))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException(
                        "Cart product not found among selected products: " + firstProductName));

        cartPage.setQuantityOfRow(0, quantity);
        product.setQuantity(quantity);
    }
}
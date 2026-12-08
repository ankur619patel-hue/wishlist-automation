package stepdefinitions;

import java.util.List;

import org.testng.Assert;

import context.TestContext;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import models.Product;
import pages.CartPage;
import pages.ProductDetailsPage;
import pages.WishlistPage;

public class CartSteps {

    private final TestContext context;
    private final WishlistPage wishlistPage;
    private final ProductDetailsPage productDetailsPage;
    private final CartPage cartPage;

    public CartSteps(TestContext context) {
        this.context = context;
        this.wishlistPage = new WishlistPage(context.getDriver());
        this.productDetailsPage = new ProductDetailsPage(context.getDriver());
        this.cartPage = new CartPage(context.getDriver());
    }

    @When("I move all wishlist products to the cart")
    public void moveWishlistProductsToCart() {
        wishlistPage.moveAllToCart();

        List<String> namesInCart = cartPage.getProductNames();
        for (Product product : context.getSelectedProducts()) {
            if (namesInCart.contains(product.getName())) {
                context.addCartProduct(product);
            }
        }

        cartPage.continueShopping();
        addOneMoreProductDirectly();
        cartPage.open();
    }

    @Then("the cart should contain the {int} selected books")
    public void verifyCartContents(int expectedCount) {
        List<String> cartNames = cartPage.getProductNames();

        Assert.assertEquals(cartNames.size(), expectedCount,
                "Unexpected number of products in cart. Cart has: " + cartNames);
        for (Product product : context.getCartProducts()) {
            Assert.assertTrue(cartNames.contains(product.getName()),
                    "Cart is missing product: " + product.getName());
        }
    }

    @When("I update the quantity of the first product to {int}")
    public void updateQuantityOfFirstProduct(int quantity) {
        String firstProductName = cartPage.getProductNames().get(0);
        Product product = context.getCartProducts().stream()
                .filter(p -> p.getName().equals(firstProductName))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException(
                        "Product not found among cart products: " + firstProductName));

        cartPage.setQuantityOfRow(0, quantity);
        product.setQuantity(quantity);
    }

    private void addOneMoreProductDirectly() {
        for (String url : context.getSearchResultUrls()) {
            productDetailsPage.open(url);
            if (!productDetailsPage.hasAddToCartButton()) {
                continue;
            }
            Product candidate = productDetailsPage.readProduct();
            if (isAlreadyInCart(candidate.getName())) {
                continue;
            }
            try {
                productDetailsPage.addToCart();
            } catch (IllegalStateException e) {
                continue;
            }
            cartPage.open();
            if (cartPage.getProductNames().contains(candidate.getName())) {
                context.addCartProduct(candidate);
                return;
            }
        }
        throw new IllegalStateException("Could not find a book that can be added to the cart directly");
    }

    private boolean isAlreadyInCart(String name) {
        return context.getCartProducts().stream().anyMatch(p -> p.getName().equals(name));
    }
}
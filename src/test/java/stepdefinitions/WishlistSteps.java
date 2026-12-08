package stepdefinitions;

import java.util.List;

import org.testng.Assert;

import context.TestContext;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import models.Product;
import pages.ProductDetailsPage;
import pages.SearchPage;
import pages.WishlistPage;

public class WishlistSteps {

    private final TestContext context;
    private final SearchPage searchPage;
    private final ProductDetailsPage productDetailsPage;
    private final WishlistPage wishlistPage;

    public WishlistSteps(TestContext context) {
        this.context = context;
        this.searchPage = new SearchPage(context.getDriver());
        this.productDetailsPage = new ProductDetailsPage(context.getDriver());
        this.wishlistPage = new WishlistPage(context.getDriver());
    }

    @When("I search for products containing {string}")
    public void searchForProducts(String keyword) {
        searchPage.searchFor(keyword);
    }

    @When("I add {int} books to the wishlist")
    public void addBooksToWishlist(int count) {
        List<String> urls = searchPage.getAllProductUrls();
        context.setSearchResultUrls(urls);

        int added = 0;
        for (String url : urls) {
            if (added == count) {
                break;
            }
            productDetailsPage.open(url);
            if (productDetailsPage.hasWishlistButton()) {
                context.addSelectedProduct(productDetailsPage.readProduct());
                productDetailsPage.addToWishlist();
                added++;
            }
        }
        Assert.assertEquals(added, count,
                "Could not find enough books that can be added to the wishlist");
    }

    @Then("the wishlist should contain {int} products")
    public void verifyWishlistCount(int expectedCount) {
        wishlistPage.open();
        List<String> actualNames = wishlistPage.getProductNames();

        Assert.assertEquals(actualNames.size(), expectedCount, "Unexpected number of products in wishlist");
        for (Product product : context.getSelectedProducts()) {
            Assert.assertTrue(actualNames.contains(product.getName()),
                    "Wishlist is missing product: " + product.getName());
        }
    }
}
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

import models.Product;
import utils.PriceUtil;

public class ProductDetailsPage extends BasePage {

    private static final By PRODUCT_NAME = By.cssSelector("div.product-name h1");
    private static final By PRODUCT_PRICE = By.cssSelector("div.product-price span");
    private static final By ADD_TO_WISHLIST_BUTTON = By.cssSelector("input.add-to-wishlist-button");
    private static final By SUCCESS_NOTIFICATION = By.cssSelector("div.bar-notification.success");

    public ProductDetailsPage(WebDriver driver) {
        super(driver);
    }

    public void open(String url) {
        driver.get(url);
    }

    public boolean hasWishlistButton() {
        return !driver.findElements(ADD_TO_WISHLIST_BUTTON).isEmpty();
    }

    public Product readProduct() {
        return new Product(getText(PRODUCT_NAME), PriceUtil.parse(getText(PRODUCT_PRICE)));
    }

    public void addToWishlist() {
        try {
            click(ADD_TO_WISHLIST_BUTTON);
            wait.until(ExpectedConditions.visibilityOfElementLocated(SUCCESS_NOTIFICATION));
        } catch (TimeoutException e) {
            throw new IllegalStateException(
                    "Could not add product to wishlist on page: " + driver.getCurrentUrl(), e);
        }
    }
}
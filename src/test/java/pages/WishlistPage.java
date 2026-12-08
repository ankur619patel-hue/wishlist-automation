package pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class WishlistPage extends BasePage {

    private static final By WISHLIST_LINK = By.cssSelector("a.ico-wishlist");
    private static final By PRODUCT_NAMES = By.cssSelector("td.product a");
    private static final By ADD_TO_CART_CHECKBOXES = By.name("addtocart");
    private static final By ADD_TO_CART_BUTTON = By.name("addtocartbutton");

    public WishlistPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        waitForNotificationToDisappear();
        click(WISHLIST_LINK);
        wait.until(ExpectedConditions.urlContains("wishlist"));
    }
    public List<String> getProductNames() {
        List<String> names = new ArrayList<>();
        try {
            wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(PRODUCT_NAMES));
        } catch (TimeoutException e) {
            return names;
        }
        for (WebElement element : driver.findElements(PRODUCT_NAMES)) {
            names.add(element.getText().trim());
        }
        return names;
    }

    public void moveAllToCart() {
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(ADD_TO_CART_CHECKBOXES));
        for (WebElement checkbox : driver.findElements(ADD_TO_CART_CHECKBOXES)) {
            if (!checkbox.isSelected()) {
                checkbox.click();
            }
        }
        click(ADD_TO_CART_BUTTON);
        wait.until(ExpectedConditions.urlContains("cart"));
    }
}
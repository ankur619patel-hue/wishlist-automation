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

    public WishlistPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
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
}
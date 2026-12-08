package pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CartPage extends BasePage {

    private static final By CART_LINK = By.cssSelector("a.ico-cart");
    private static final By PRODUCT_NAMES = By.cssSelector("td.product a");
    private static final By QUANTITY_INPUTS = By.cssSelector("td.qty input");
    private static final By UPDATE_CART_BUTTON = By.name("updatecart");
    private static final By CONTINUE_SHOPPING_BUTTON = By.name("continueshopping");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        waitForNotificationToDisappear();
        click(CART_LINK);
        wait.until(ExpectedConditions.urlContains("cart"));
    }
    public void continueShopping() {
        click(CONTINUE_SHOPPING_BUTTON);
        wait.until(ExpectedConditions.not(ExpectedConditions.urlContains("cart")));
    }

    public List<String> getProductNames() {
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(PRODUCT_NAMES));
        List<String> names = new ArrayList<>();
        for (WebElement element : driver.findElements(PRODUCT_NAMES)) {
            names.add(element.getText().trim());
        }
        return names;
    }

    public void setQuantityOfRow(int rowIndex, int quantity) {
        List<WebElement> inputs = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(QUANTITY_INPUTS));
        WebElement input = inputs.get(rowIndex);
        input.clear();
        input.sendKeys(String.valueOf(quantity));
        click(UPDATE_CART_BUTTON);
        wait.until(ExpectedConditions.stalenessOf(input));
    }
}
package pages;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import utils.PriceUtil;

public class CartPage extends BasePage {

    private static final By CART_LINK = By.cssSelector("a.ico-cart");
    private static final By PRODUCT_NAMES = By.cssSelector("td.product a");
    private static final By QUANTITY_INPUTS = By.cssSelector("td.qty input");
    private static final By UPDATE_CART_BUTTON = By.name("updatecart");
    private static final By CONTINUE_SHOPPING_BUTTON = By.name("continueshopping");
    private static final By SUB_TOTAL = By.xpath( "//td[contains(normalize-space(.),'Sub-Total')]/following-sibling::td//span[@class='product-price']");    private static final By COUPON_INPUT = By.name("discountcouponcode");
    private static final By APPLY_COUPON_BUTTON = By.name("applydiscountcouponcode");
    private static final By COUPON_MESSAGE = By.cssSelector("div.coupon-box div.message");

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

    public BigDecimal getDisplayedSubTotal() {
        return PriceUtil.parse(getText(SUB_TOTAL));
    }

    public void applyCoupon(String code) {
        type(COUPON_INPUT, code);
        click(APPLY_COUPON_BUTTON);
    }

    public String getCouponMessage() {
        return getText(COUPON_MESSAGE);
    }
}
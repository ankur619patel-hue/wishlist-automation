package pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class SearchPage extends BasePage {

    private static final By SEARCH_BOX = By.id("small-searchterms");
    private static final By SEARCH_BUTTON = By.cssSelector("input.search-box-button");
    private static final By PRODUCT_LINKS = By.cssSelector("div.product-item h2.product-title a");

    public SearchPage(WebDriver driver) {
        super(driver);
    }

    public void searchFor(String keyword) {
        type(SEARCH_BOX, keyword);
        click(SEARCH_BUTTON);
    }

    public List<String> getProductUrls(int count) {
        List<WebElement> links = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(PRODUCT_LINKS));
        if (links.size() < count) {
            throw new IllegalStateException(
                    "Expected at least " + count + " search results but found " + links.size());
        }
        List<String> urls = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            urls.add(links.get(i).getAttribute("href"));
        }
        return urls;
    }
}
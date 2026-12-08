package pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

public class SearchPage extends BasePage {

    private static final String BOOKS_CATEGORY = "Books";

    private static final By SEARCH_BOX = By.id("small-searchterms");
    private static final By HEADER_SEARCH_BUTTON = By.cssSelector("input.search-box-button");
    private static final By ADVANCED_SEARCH_CHECKBOX = By.id("As");
    private static final By CATEGORY_DROPDOWN = By.id("Cid");
    private static final By SEARCH_IN_DESCRIPTIONS_CHECKBOX = By.id("Sid");
    private static final By PAGE_SEARCH_BUTTON = By.cssSelector("input.search-button");
    private static final By PRODUCT_LINKS = By.cssSelector("div.product-item h2.product-title a");

    public SearchPage(WebDriver driver) {
        super(driver);
    }

    public void searchFor(String keyword) {
        type(SEARCH_BOX, keyword);
        click(HEADER_SEARCH_BUTTON);
        refineToBooksCategory();
    }

    private void refineToBooksCategory() {
        click(ADVANCED_SEARCH_CHECKBOX);
        Select category = new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(CATEGORY_DROPDOWN)));
        category.selectByVisibleText(BOOKS_CATEGORY);
        click(SEARCH_IN_DESCRIPTIONS_CHECKBOX);
        click(PAGE_SEARCH_BUTTON);
    }

    public List<String> getAllProductUrls() {
        List<WebElement> links = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(PRODUCT_LINKS));
        List<String> urls = new ArrayList<>();
        for (WebElement link : links) {
            urls.add(link.getAttribute("href"));
        }
        return urls;
    }
}
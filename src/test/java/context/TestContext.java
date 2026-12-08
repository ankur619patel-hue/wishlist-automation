package context;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebDriver;

import models.Product;

public class TestContext {

    private WebDriver driver;
    private String email;
    private List<String> searchResultUrls = new ArrayList<>();
    private final List<Product> selectedProducts = new ArrayList<>();
    private final List<Product> cartProducts = new ArrayList<>();

    public WebDriver getDriver() {
        return driver;
    }

    public void setDriver(WebDriver driver) {
        this.driver = driver;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<String> getSearchResultUrls() {
        return searchResultUrls;
    }

    public void setSearchResultUrls(List<String> searchResultUrls) {
        this.searchResultUrls = searchResultUrls;
    }

    public List<Product> getSelectedProducts() {
        return selectedProducts;
    }

    public void addSelectedProduct(Product product) {
        selectedProducts.add(product);
    }

    public List<Product> getCartProducts() {
        return cartProducts;
    }

    public void addCartProduct(Product product) {
        cartProducts.add(product);
    }
}
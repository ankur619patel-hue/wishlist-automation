package context;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebDriver;

import models.Product;

public class TestContext {

    private WebDriver driver;
    private String email;
    private final List<Product> selectedProducts = new ArrayList<>();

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

    public List<Product> getSelectedProducts() {
        return selectedProducts;
    }

    public void addSelectedProduct(Product product) {
        selectedProducts.add(product);
    }
}
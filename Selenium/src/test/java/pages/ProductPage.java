package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage {
    private WebDriver driver;

    private By title = By.id("productTitle");
    private By addToCart = By.id("add-to-cart-button");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getProductTitle() {
        try {
            return driver.findElement(title).getText();
        } catch (Exception e) {
            return null;
        }
    }

    public boolean addToCart() {
        try {
            driver.findElement(addToCart).click();
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}

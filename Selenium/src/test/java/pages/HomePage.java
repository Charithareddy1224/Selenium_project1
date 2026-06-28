package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage {
    private WebDriver driver;

    private By searchBox = By.id("twotabsearchtextbox");
    private By searchButton = By.id("nav-search-submit-button");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void goToHomePage() {
        driver.get("https://www.amazon.com/");
    }

    public void searchFor(String query) {
        WebElement box = driver.findElement(searchBox);
        box.clear();
        box.sendKeys(query);
        // press enter as fallback
        box.sendKeys(Keys.ENTER);
    }

}

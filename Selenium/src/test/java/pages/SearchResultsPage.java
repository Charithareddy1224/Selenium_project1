package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SearchResultsPage {
    private WebDriver driver;

    private By results = By.cssSelector("div.s-main-slot div[data-component-type='s-search-result']");
    private By resultTitle = By.cssSelector("h2 a span");

    public SearchResultsPage(WebDriver driver) {
        this.driver = driver;
    }

    public int getNumberOfResultsOnPage() {
        List<WebElement> elems = driver.findElements(results);
        return elems.size();
    }

    public String getFirstResultTitle() {
        List<WebElement> elems = driver.findElements(results);
        if (elems.isEmpty()) return null;
        WebElement first = elems.get(0);
        WebElement title = first.findElement(resultTitle);
        return title.getText();
    }

    public void openFirstResult() {
        List<WebElement> elems = driver.findElements(results);
        if (elems.isEmpty()) return;
        WebElement first = elems.get(0);
        WebElement link = first.findElement(By.cssSelector("h2 a"));
        link.click();
    }
}

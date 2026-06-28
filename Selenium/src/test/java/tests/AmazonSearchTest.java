package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.HomePage;
import pages.ProductPage;
import pages.SearchResultsPage;

public class AmazonSearchTest extends BaseTest {

    @Test(description = "Search for a product and verify results are shown")
    public void testSearchReturnsResults() {
        HomePage home = new HomePage(driver);
        home.goToHomePage();
        home.searchFor("wireless mouse");

        SearchResultsPage results = new SearchResultsPage(driver);
        int count = results.getNumberOfResultsOnPage();
        Assert.assertTrue(count > 0, "Expected at least one search result, but found " + count);
    }

    @Test(description = "First result title should contain the search keyword")
    public void testFirstResultTitleContainsQuery() {
        String query = "headphones";
        HomePage home = new HomePage(driver);
        home.goToHomePage();
        home.searchFor(query);

        SearchResultsPage results = new SearchResultsPage(driver);
        String title = results.getFirstResultTitle();
        Assert.assertNotNull(title, "First result title should not be null");
        Assert.assertTrue(title.toLowerCase().contains("headphone") || title.toLowerCase().contains("headphones"), "Expected title to mention headphones, but was: " + title);
    }

    @Test(description = "Open first result and verify product page has a title")
    public void testOpenFirstResultShowsProductTitle() throws InterruptedException {
        HomePage home = new HomePage(driver);
        home.goToHomePage();
        home.searchFor("ssd");

        SearchResultsPage results = new SearchResultsPage(driver);
        results.openFirstResult();

        ProductPage product = new ProductPage(driver);
        // simple wait for the product title to load implicitly by retrying a few times
        String productTitle = product.getProductTitle();
        Assert.assertNotNull(productTitle, "Expected product page to have title");
        Assert.assertFalse(productTitle.trim().isEmpty(), "Product title should not be empty");
    }
}

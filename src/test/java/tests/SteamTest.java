package tests;

import models.GameItem;
import models.SearchData;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.SearchResultsPage;
import utils.TestDataReader;
import java.util.ArrayList;
import java.util.List;

public class SteamTest extends BaseTest {
    private final SearchResultsPage searchResultsPage = new SearchResultsPage();

    @DataProvider(name = "searchData")
    public Object[][] getSearchData() {
        SearchData[] searchData = TestDataReader.getSearchData();
        Object[][] data= new Object[searchData.length][1];

        for (int i=0; i < searchData.length; i++) {
            data[i][0] = searchData[i];
        }
        return data;
    }

    @Test(dataProvider = "searchData")
    public void filterAndSortByPriceTest(SearchData searchData) throws InterruptedException {
        Assert.assertTrue(mainPage.state().waitForDisplayed(), "Steam main page is not opened");
        mainPage.search(searchData.getSearchText());
        Assert.assertTrue(searchResultsPage.state().waitForDisplayed(), "Search results page is not opened");
        Assert.assertTrue(searchResultsPage.getGamesCount() > 0, "Game list is empty");

        searchResultsPage.checkOsFilter(searchData.getOsFilter());
        Thread.sleep(3000);
        Assert.assertTrue(searchResultsPage.isOsFilterChecked(searchData.getOsFilter()), "OS filter is not checked");

        searchResultsPage.checkPlayersFilter(searchData.getPlayersFilter());
        Thread.sleep(3000);
        Assert.assertTrue(searchResultsPage.isPlayersFilterChecked(searchData.getPlayersFilter()), "Players filter is not checked");

        searchResultsPage.sortBy(searchData.getSortOption());
        Thread.sleep(5000);

        List<Double> prices = new ArrayList<>();
        for (GameItem game : searchResultsPage.getFirstGames(searchData.getGamesCount())) {
            try {prices.add(Double.parseDouble(game.getPrice().replace("$", "")));}
            catch (Exception e) {
                System.out.println("Ignoring error: " + e.getMessage());
            }
        }

        List<Double> expected = new ArrayList<>(prices);

        for (int i=0; i < expected.size(); i++) {
            for (int j=0; j < expected.size() - i; j++) {
                try {
                    boolean swap = searchData.isAscending() ? expected.get(j) > expected.get(j + 1) : expected.get(j) < expected.get(j + 1);
                    if (swap) {
                        Double temp = expected.get(j);
                        expected.set(j, expected.get(j + 1));
                        expected.set(j + 1, temp);
                    }
                } catch (Exception ignored) {
                }
            }
        }

        Assert.assertEquals(prices.toString(), expected.toString());
    }
/*


    @Test
    public void STEAM_TC_003() {
        WebDriver driver = new ChromeDriver();

        driver.get("https://store.steampowered.com/");

        Assert.assertNotNull(driver.getTitle());
        Assert.assertNotNull(driver.findElement(By.tagName("body")));
        Assert.assertNotNull(driver.findElement(By.tagName("body")));
    }
 */
}

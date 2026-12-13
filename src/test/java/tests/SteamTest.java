package tests;

import models.GameItem;
import models.SearchData;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.SearchResultsPage;
import utils.StringUtils;
import utils.TestDataReader;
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
    public void filterAndSortByPriceTest(SearchData searchData) {
        Assert.assertTrue(mainPage.state().waitForDisplayed(), "Steam main page is not opened");
        mainPage.search(searchData.getSearchText());
        Assert.assertTrue(searchResultsPage.state().waitForDisplayed(), "Search results page is not opened");
        Assert.assertTrue(searchResultsPage.getGamesCount() > 0, "Game list is empty");

        searchResultsPage.checkOsFilter(searchData.getOsFilter());
        Assert.assertTrue(searchResultsPage.isOsFilterChecked(searchData.getOsFilter()), "OS filter is not checked");

        searchResultsPage.checkPlayersFilter(searchData.getPlayersFilter());
        Assert.assertTrue(searchResultsPage.isPlayersFilterChecked(searchData.getPlayersFilter()), "Players filter is not checked");

        searchResultsPage.sortBy(searchData.getSortOption());

        // Some DLCs have no price at all (Steam doesn't sell them alone), they are not free, so we skip them
        List<GameItem> games = searchResultsPage.getGames().stream()
                .filter(game -> !game.getPrice().isEmpty())
                .limit(searchData.getGamesCount())
                .toList();
        Assert.assertEquals(games.size(), searchData.getGamesCount(), "There are not enough games with price");

        List<Double> prices = games.stream()
                .map(game -> StringUtils.getPriceFromString(game.getPrice()))
                .toList();

        for (int i= 1; i < prices.size(); i++) {
            String message = String.format("%s: '%s' is not sorted after '%s'", searchData.getTestCase(), games.get(i).getTitle(), games.get(i - 1).getTitle());
            if (searchData.isAscending()) {
                Assert.assertTrue(prices.get(i - 1) <= prices.get(i), message);
            } else {
                Assert.assertTrue(prices.get(i - 1) >= prices.get(i), message);
            }
        }
    }

    @Test(enabled = false, description = "STEAM-404: Maintenance")
    public void STEAM_TC_003() {
        Assert.assertTrue(mainPage.state().waitForDisplayed(), "Steam main page is not opened");
    }
}

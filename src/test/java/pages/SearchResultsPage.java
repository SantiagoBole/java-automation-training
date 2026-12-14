package pages;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.core.elements.ElementsCount;
import aquality.selenium.elements.ElementType;
import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.elements.interfaces.ILabel;
import aquality.selenium.forms.Form;
import models.GameItem;
import org.openqa.selenium.By;

import java.util.ArrayList;
import java.util.List;

public class SearchResultsPage extends Form {
    private static final String FILTER_XPATH = "//div[@data-param='%s' and @data-loc='%s']";
    private static final String FILTER_BLOCK_XPATH = "//div[@data-collapse-name='%s']//div[contains(@class,'block_header')]";
    private static final String OS_FILTER = "os";
    private static final String PLAYERS_FILTER = "category3";
    private final By gameRow = By.xpath("//div[@id='search_resultsRows']/a");
    private final By gameTitle = By.xpath(".//span[@class='title']");
    private final By gamePrice = By.xpath(".//div[contains(@class,'discount_final_price')]");
    private final IButton sortButton = getElementFactory().getButton(By.id("sort_by_trigger"), "Sort by");
    private final ILabel resultsContainer = getElementFactory().getLabel(By.id("search_result_container"), "Results container");

    public SearchResultsPage() {
        super(By.id("search_resultsRows"), "Search Results");
    }

    public int getGamesCount() {
        return getGameRows().size();
    }

    public void checkOsFilter(String name) {
        checkFilter(OS_FILTER, name);
    }

    public boolean isOsFilterChecked(String name) {
        return isFilterChecked(OS_FILTER, name);
    }

    public void checkPlayersFilter(String name) {
        checkFilter(PLAYERS_FILTER, name);
    }

    public boolean isPlayersFilterChecked(String name) {
        return isFilterChecked(PLAYERS_FILTER, name);
    }

    public void sortBy(String option) {
        sortButton.getJsActions().scrollToTheCenter();
        sortButton.click();
        getElementFactory().getButton(By.id(option), option).click();
        waitForResults(option);
    }

    public List<GameItem> getGames() {
        List<GameItem> games = new ArrayList<>();
        for (ILabel row : getGameRows()) {
            String title = row.findChildElement(gameTitle, "Game title", ElementType.LABEL).getText();
            List<ILabel> priceLabels = row.findChildElements(gamePrice, ILabel.class, ElementsCount.ANY);
            String price = priceLabels.isEmpty() ? "" : priceLabels.get(0).getText();
            games.add(new GameItem(title, price));
        }
        return games;
    }

    private void checkFilter(String group, String name) {
        ILabel filter = getFilter(group, name);
        if (!filter.state().isDisplayed()) {
            ILabel filterBlock = getElementFactory().getLabel(By.xpath(String.format(FILTER_BLOCK_XPATH, group)), group + " filters");
            filterBlock.getJsActions().scrollToTheCenter();
            filterBlock.click();
            filter.state().waitForDisplayed();
        }
        filter.getJsActions().scrollToTheCenter();
        filter.click();
        waitForResults(filter.getAttribute("data-value"));
    }

    private void waitForResults(String urlValue) {
        AqualityServices.getConditionalWait().waitFor(() -> AqualityServices.getBrowser().getCurrentUrl().contains(urlValue)
                && !String.valueOf(resultsContainer.getAttribute("style")).contains("opacity"));
    }

    private boolean isFilterChecked(String group, String name) {
        return getFilter(group, name).getAttribute("class").contains("checked");
    }
    private ILabel getFilter(String group, String name) {
        return getElementFactory().getLabel(By.xpath(String.format(FILTER_XPATH, group, name)), name + " filter");
    }

    private List<ILabel> getGameRows() {
        return getElementFactory().findElements(gameRow, "Game row", ElementType.LABEL);
    }
}

package pages;

import aquality.selenium.elements.interfaces.ITextBox;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;

public class MainPage extends Form {
    private final By searchBoxPath = By.xpath("//input[@name='term' and @role='combobox']");
    private final ITextBox searchBox = getElementFactory().getTextBox(searchBoxPath, "Search box");

    public MainPage() {
        super(By.id("home_maincap_v7"), "Steam Main Page");
    }

    public void search(String text) {
        searchBox.clearAndType(text);
        searchBox.sendKeys(Keys.ENTER);
    }
}

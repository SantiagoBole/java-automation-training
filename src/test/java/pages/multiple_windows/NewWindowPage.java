package pages.multiple_windows;

import aquality.selenium.elements.interfaces.ILabel;
import aquality.selenium.elements.interfaces.ITextBox;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;

public class NewWindowPage extends Form {
    private final By textPath = By.xpath("//h3[contains(text(), 'New Window')]");
    private final ILabel text = getElementFactory().getLabel(textPath, "New window title");

    public NewWindowPage() {
        super(By.tagName("h3"), "New Window");
    }

    public String getTextDisplayed() {
        return text.getText();
    }
}

package pages;

import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.elements.interfaces.ITextBox;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;

public class DynamicControlsPage extends Form {
    private final By changeStateButtonPath = By.xpath("//button[@onclick='swapInput()']");
    private final IButton changeStateButton = getElementFactory().getButton(changeStateButtonPath, "Enable/Disable button");

    private final By boxToWritePath = By.xpath("//input[@type='text']");
    private final ITextBox boxToWrite = getElementFactory().getTextBox(boxToWritePath, "Enable/Disable input");

    public DynamicControlsPage() {
        super(By.xpath("//h4[contains(text(),'Dynamic Controls')]"), "Dynamic Controls");
    }

    public void enableInput() {
        changeStateButton.clickAndWait();
    }

    public boolean isInputEnabled() {
        return boxToWrite.state().waitForEnabled();
    }

    public void writeTextToInput(String text) {
        boxToWrite.type(text);
    }

    public String getTextWritten() {
        return boxToWrite.getValue();
    }
}

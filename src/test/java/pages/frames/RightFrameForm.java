package pages.frames;

import aquality.selenium.elements.interfaces.ILabel;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;

public class RightFrameForm extends Form {

    private final ILabel textOfFrame = getElementFactory().getLabel(By.tagName("body"), "Right text");

    public RightFrameForm() {
        super(By.xpath("//body[contains(text(), 'RIGHT')]"), "Right Frame");
    }

    public String getText() {
        return textOfFrame.getText();
    }
}

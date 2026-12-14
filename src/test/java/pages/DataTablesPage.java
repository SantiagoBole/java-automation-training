package pages;

import aquality.selenium.elements.ElementType;
import aquality.selenium.elements.interfaces.ILabel;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;

import java.util.ArrayList;
import java.util.List;

public class DataTablesPage extends Form {
    private static final String NAME = "Data Tables";
    private final By due = By.xpath("//*[@id='table1']//td[4]");

    public DataTablesPage() {
        super(By.xpath("//h3[text()='Data Tables']"), NAME);
    }

    public List<String> getFirstDueList() {
        List<String> allDues = new ArrayList<>();
        for (ILabel dueLabel : getFirstDueLblList()) {
            allDues.add(dueLabel.getText());
        }
        return allDues;
    }

    private List<ILabel> getFirstDueLblList() {
        return getElementFactory().findElements(due, "Due cell", ElementType.LABEL);
    }
}

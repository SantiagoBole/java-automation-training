package pages;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.elements.interfaces.IElement;
import aquality.selenium.elements.interfaces.ILabel;
import aquality.selenium.elements.interfaces.ILink;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;

public class BasicAuthPage extends Form {
    private static final String NAME = "Basic Auth";
    private final By successMessageXpath = By.xpath("//p[contains(text(),'Congratulations! You must have the proper credentials.')]");
    private final ILabel successMessage = getElementFactory().getLabel(successMessageXpath, "Success message");

    public BasicAuthPage() {
        super(By.xpath("//h1[text()='Basic Auth']"), NAME);
    }

    public boolean isSuccessMsgDisplayed() {
        return successMessage.state().isDisplayed();
    }

    public void setBasicAuth(String domain, String username, String password) {
        AqualityServices.getBrowser().network().addBasicAuthentication(domain, username, password);
    }
}

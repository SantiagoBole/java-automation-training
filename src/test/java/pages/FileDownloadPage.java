package pages;

import aquality.selenium.elements.interfaces.ILink;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;

import java.io.File;

public class FileDownloadPage extends Form {
    private static final String NAME = "File Download";

    public FileDownloadPage() {
        super(By.xpath("//h1[text()='File Download']"), NAME);
    }

    public void clickFileDownloadLink(String name) {
        getFileDownloadLink(name).click();
    }

    public boolean isFileDownloadLinkDisplayed(String name) {
        return getFileDownloadLink(name).state().isDisplayed();
    }

    private ILink getFileDownloadLink(String name) {
         return getElementFactory().getLink(
                By.xpath(String.format("//a[text()='%s']", name)),
                name
        );
    }
}

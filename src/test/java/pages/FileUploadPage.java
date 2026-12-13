package pages;

import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.elements.interfaces.ILabel;
import aquality.selenium.elements.interfaces.ITextBox;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;

import java.io.File;
import java.nio.file.Path;

public class FileUploadPage extends Form {
    private final By inputPath = By.id("file-upload");
    private final ITextBox input = getElementFactory().getTextBox(inputPath, "File input");

    private final By fileUploadedPath = By.id("uploaded-files");
    private final ILabel fileUploaded = getElementFactory().getLabel(fileUploadedPath, "Uploaded file name");

    private final By clickToUploadPath = By.id("file-submit");
    private final IButton clickToUpload = getElementFactory().getButton(clickToUploadPath, "Upload button");

    public FileUploadPage() {
        super(By.xpath("//h3[contains(text(), 'File Uploader')]"), "File Uploader");
    }

    public void selectFileToUpload(String path) {
        input.type(path);
    }

    public void clickToUploadFile() {
        clickToUpload.state().waitForClickable();
        clickToUpload.click();
    }

    public String getUploadedFileName() {
        return fileUploaded.getText();
    }
}

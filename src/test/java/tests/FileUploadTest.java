package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.nio.file.Path;
import java.nio.file.Paths;

public class FileUploadTest extends BaseTest {
    private final String FILE_NAME = "file.json";
    private final String filePath = RELATIVE_RESOURCE_PATH + FILE_NAME;
    private final By FILE_UPLOAD = By.linkText("File Upload");
    //private final By successUpload = By.xpath("//div[@id='uploaded-files']");
    private final By successUpload = By.id("uploaded-files");
    private final By chooseFile = By.id("file-upload");
    private final By submitFile = By.id("file-submit");
    private final Path fileToUpload = Paths.get(ABSOLUTE_RESOURCE_PATH, FILE_NAME);
    @Test
    public void fileUploadTest() {
        driver.findElement(FILE_UPLOAD).click();
        //File fileToUpload = new File(filePath);
        //If we want to use fileToUpload as a file and not a Path, we use 'getAbsolutePath'

        driver.findElement(chooseFile).sendKeys(fileToUpload.toAbsolutePath().toString());
        //upload

        driver.findElement(submitFile).click();

        Assert.assertEquals(driver.findElement(successUpload).getText(), FILE_NAME, "Not the same file / File not uploaded");
    }
}

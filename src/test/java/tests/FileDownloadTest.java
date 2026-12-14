package tests;

import org.awaitility.Awaitility;
import org.awaitility.core.ConditionTimeoutException;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.concurrent.TimeUnit;

public class FileDownloadTest extends BaseTest {
    // Make sure that the name of the file is present on the page before running the test
    private final String FILE_NAME = "test.txt";
    private final By FILE_DOWNLOAD = By.linkText("File Download");
    private final By FILE_NAME_XPATH = By.linkText(FILE_NAME);
    private final Path downloadedPath = Paths.get(ABSOLUTE_RESOURCE_PATH, FILE_NAME);
    ////a[@href='download/test.txt']
    @Test
    public void fileDownloadTest() {
        driver.findElement(FILE_DOWNLOAD).click();
        Assert.assertTrue(driver.findElement(FILE_NAME_XPATH).isDisplayed(), "File is not displayed");
        driver.findElement(FILE_NAME_XPATH).click();
        Assert.assertTrue(isFileExist(downloadedPath));
    }

    private boolean isFileExist(Path path){
        try{
            Awaitility.waitAtMost(MAX_WAIT, TimeUnit.SECONDS).until(()-> Files.exists(path));
        }catch(ConditionTimeoutException condition){
        return false;
        }
        return true;
    }

    @AfterMethod
    public void deleteFile() throws IOException {
    Files.deleteIfExists(downloadedPath);
    }
}

package stepdefinitions;

import io.cucumber.guice.ScenarioScoped;
import io.cucumber.java.After;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.FileDownloadPage;
import utils.FileUtils;
import utils.TestDataReader;

import java.io.File;

@ScenarioScoped
public class DownloadPageSteps {
    private final FileDownloadPage fileDownloadPage = new FileDownloadPage();
    // Make sure that the name of the file is present on the page before running the test
    private final String fileName = TestDataReader.getFileData().getDownloadFile();
    private File downloadedFile;

    @Then("The file is displayed")
    public void theFileIsDisplayed(){
        Assert.assertTrue(fileDownloadPage.isFileDownloadLinkDisplayed(fileName), "File is not displayed");
    }
    @When("I download the file")
    public void iDownloadTheFile(){
        fileDownloadPage.clickFileDownloadLink(fileName);
    }

    @Then("The file is correctly downloaded")
    public void theFileIsDownloaded(){
        downloadedFile = fileDownloadPage.getDownloadedFile(fileName);
        Assert.assertTrue(FileUtils.isFileExist(downloadedFile), "File is not downloaded");
    }

    @After
    public void deleteFile(){
        if(downloadedFile != null){
            FileUtils.deleteFileIfExist(downloadedFile);
        }
    }
}

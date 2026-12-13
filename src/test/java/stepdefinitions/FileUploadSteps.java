package stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.FileUploadPage;
import utils.TestDataReader;

import java.io.File;

public class FileUploadSteps {
    private final FileUploadPage fileUploadPage = new FileUploadPage();
    private final String fileName = TestDataReader.getFileData().getUploadFile();

    @When("I upload the file")
    public void iUploadTheFile(){
        fileUploadPage.selectFileToUpload(new File(TestDataReader.TEST_DATA_PATH + fileName).getAbsolutePath());
        fileUploadPage.clickToUploadFile();
    }
    @Then("The file name is correct")
    public void theFileNameIsCorrect(){
        Assert.assertEquals(fileUploadPage.getUploadedFileName(), fileName, "Not the same file");
    }
}

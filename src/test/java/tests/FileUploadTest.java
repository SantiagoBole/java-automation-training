package tests;

import constants.MainPageNavigation;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.FileUploadPage;
import utils.TestDataReader;

import java.io.File;

public class FileUploadTest extends BaseTest {
    private final String fileName = TestDataReader.getFileData().getUploadFile();
    private final String filePath = TestDataReader.TEST_DATA_PATH + fileName;
    private final FileUploadPage fileUploadPage = new FileUploadPage();
    @Test
    public void fileUploadTest() {
        mainPage.clickNavigationLink(MainPageNavigation.FILE_UPLOAD);
        fileUploadPage.selectFileToUpload(new File(filePath).getAbsolutePath());
        fileUploadPage.clickToUploadFile();
        Assert.assertEquals(fileUploadPage.getUploadedFileName(), fileName, "Uploaded file name is not correct");
    }
}

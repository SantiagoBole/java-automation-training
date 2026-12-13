package listeners;

import aquality.selenium.browser.AqualityServices;
import io.qameta.allure.Attachment;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ScreenshotListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        if (!AqualityServices.isBrowserStarted()) {
            AqualityServices.getLogger().warn("Browser is not started, screenshot is not taken");
            return;
        }
        attachScreenshot();
        attachPageSource();
    }

    @Attachment(value = "Screenshot on failure", type = "image/png")
    private byte[] attachScreenshot() {
        return AqualityServices.getBrowser().getScreenshot();
    }

    @Attachment(value = "Page source on failure", type = "text/html", fileExtension = ".html")
    private String attachPageSource() {
        return AqualityServices.getBrowser().getDriver().getPageSource();
    }
}

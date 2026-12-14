package tests;

import aquality.selenium.browser.AqualityServices;
import listeners.ScreenshotListener;
import utils.EnvConfigReader;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;

@Listeners(ScreenshotListener.class)
public abstract class BaseTest {

    @BeforeMethod
    public void setup() {
        AqualityServices.getBrowser().maximize();
        AqualityServices.getBrowser().goTo(EnvConfigReader.getEnvData().getHost());
    }

    @AfterMethod
    public void teardown() {
        if (AqualityServices.isBrowserStarted()) {
            AqualityServices.getBrowser().quit();
        }
    }
}

package tests;

import constants.MainPageNavigation;
import org.testng.Assert;
import pages.multiple_windows.MultipleWindowsPage;
import pages.multiple_windows.NewWindowPage;
import org.testng.annotations.Test;
import utils.WindowHelper;

import static aquality.selenium.browser.AqualityServices.getBrowser;

public class MultipleWindowsTest extends BaseTest {
    private final MultipleWindowsPage multipleWindowsPage = new MultipleWindowsPage();
    private final NewWindowPage newWindowPage = new NewWindowPage();

    public static final String NEW_WINDOW_TEXT = "New Window";

    @Test
    public void shouldOpenNewWindow() {
        mainPage.clickNavigationLink(MainPageNavigation.MULTIPLE_WINDOWS);
        multipleWindowsPage.clickHere();
        Assert.assertTrue(WindowHelper.isNewWindowOpened(), "New tab is not opened");
        WindowHelper.switchToNewWindow();
        Assert.assertEquals(newWindowPage.getTextDisplayed(), NEW_WINDOW_TEXT, "New window title is not correct");

    }
}

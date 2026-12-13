package tests;

import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.MainPage;
import utils.WaitUtils;

@Epic("User Inyerface Game Flow")
@Feature("Session Timer")
public class SessionTimerTests extends BaseTest {
    private static final String EXPECTED_TIMER_VALUE = "00:00:00";
    private static final long TIMER_DISPLAY_TIMEOUT_MS = 455;

    @Test
    @TmsLink("TC4")
    @Story("Timer initialization")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Open the game page and check that the timer starts from 00:00:00")
    public void checkTimerInitialValue() {
        MainPage mainPage = new MainPage();
        Assert.assertTrue(mainPage.state().waitForDisplayed(), "Main page should be displayed");

        WaitUtils.sleep(TIMER_DISPLAY_TIMEOUT_MS);
        Assert.assertEquals(mainPage.getTimerValue(), EXPECTED_TIMER_VALUE,
                "Timer should have initial value right after the main page is opened");
    }
}

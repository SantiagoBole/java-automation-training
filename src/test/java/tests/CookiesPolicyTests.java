package tests;

import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

@Epic("User Inyerface Legal")
@Feature("Cookies Policy")
public class CookiesPolicyTests extends BaseTest {

    @Test
    @TmsLink("TC3")
    @Story("Dismiss cookies banner")
    @Severity(SeverityLevel.NORMAL)
    @Description("Wait for the cookies banner, close it with Not really, no and check it is not displayed anymore")
    public void dismissCookiesBanner() {
        CookieForm cookieForm = new MainPage().getCookieForm();
        Assert.assertTrue(cookieForm.state().waitForDisplayed(), "Cookies form should be displayed");
        cookieForm.clickAcceptCookiesBtn();
        Assert.assertTrue(cookieForm.state().waitForNotDisplayed(), "Cookies form should be hidden");
    }
}

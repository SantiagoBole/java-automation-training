package stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.JavaScriptAlertsPage;

public class JavaScriptAlertPageSteps {
    private final JavaScriptAlertsPage alertsPage = new JavaScriptAlertsPage();

    @When("I make the alert appear")
    public void iMakeTheAlertAppear(){
        alertsPage.clickForJsAlertBtn();
    }
    @When("I accept the alert")
    public void iAcceptTheAlert(){
        alertsPage.acceptAlert();
    }
    @Then("The success message appears")
    public void theSuccessMessageAppears(){
        Assert.assertTrue(alertsPage.isSuccessLabelDisplayed(), "Message is not displayed");
    }
}

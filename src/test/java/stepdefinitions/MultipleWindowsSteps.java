package stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.multiple_windows.MultipleWindowsPage;
import pages.multiple_windows.NewWindowPage;
import utils.WindowHelper;

public class MultipleWindowsSteps {
    private final MultipleWindowsPage multipleWindowsPage = new MultipleWindowsPage();
    private final NewWindowPage newWindowPage = new NewWindowPage();

    @When("I open a new window")
    public void iOpenANewWindow(){
        multipleWindowsPage.clickHere();
    }
    @Then("The new tab is opened")
    public void theNewTabIsOpened(){
        Assert.assertTrue(WindowHelper.isNewWindowOpened(), "New tab is not opened");
    }
    @Then("The new window appears")
    public void theNewWindowAppears(){
        WindowHelper.switchToNewWindow();
        Assert.assertEquals(newWindowPage.getTextDisplayed(), "New Window", "New window is not displayed");
    }
}

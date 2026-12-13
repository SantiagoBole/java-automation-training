package stepdefinitions;

import io.cucumber.guice.ScenarioScoped;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.DynamicControlsPage;

import java.util.UUID;

@ScenarioScoped
public class EnableSteps {
    private final DynamicControlsPage dynamicControlsPage = new DynamicControlsPage();
    private final String message = UUID.randomUUID().toString();
    @When("I activate the field")
    public void iActivateThefield(){
        dynamicControlsPage.enableInput();
    }
    @Then("The field is enabled")
    public void theFieldIsEnabled(){
        Assert.assertTrue(dynamicControlsPage.isInputEnabled(), "Element is not enabled");
    }

    @When("I write a random text")
    public void iWriteARandomText(){
        dynamicControlsPage.writeTextToInput(message);
    }
    @Then("My text is displayed")
    public void myTextIsDisplayed(){
        Assert.assertEquals(dynamicControlsPage.getTextWritten(), message, "Text is different");
    }

}

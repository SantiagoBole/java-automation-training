package stepdefinitions;

import io.cucumber.java.en.When;
import utils.WindowHelper;

public class BrowserSteps {

    @When("I go to the new window")
    public void iGoToTheNewWindow(){
        WindowHelper.switchToNewWindow();
    }
}

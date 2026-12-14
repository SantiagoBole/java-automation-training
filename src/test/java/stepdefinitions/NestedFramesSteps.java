package stepdefinitions;

import io.cucumber.java.en.Then;
import org.testng.Assert;
import pages.frames.NestedFramesPage;

public class NestedFramesSteps {
    private final NestedFramesPage nestedFramesPage = new NestedFramesPage();

    @Then("The left frame says {string}")
    public void theLeftFrameSays(String text){
        Assert.assertEquals(nestedFramesPage.getLeftFrameText(), text, "Left frame text is not correct");
    }
    @Then("The right frame says {string}")
    public void theRightFrameSays(String text){
        Assert.assertEquals(nestedFramesPage.getRightFrameText(), text, "Right frame text is not correct");
    }
}

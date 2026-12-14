package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.testng.Assert;
import pages.BasicAuthPage;
import utils.EnvDataReader;
import utils.TestDataReader;

public class BasicAuthSteps {
    private final BasicAuthPage basicAuthPage = new BasicAuthPage();

    @Given("I have the basic auth credentials")
    public void iHaveTheBasicAuthCredentials(){
        basicAuthPage.setBasicAuth(EnvDataReader.getEnvData().getDomain(),
                TestDataReader.getBasicAuthData().getUsername(),
                TestDataReader.getBasicAuthData().getPassword());
    }
    @Then("The congratulations message appears")
    public void theCongratulationsMessageAppears(){
        Assert.assertTrue(basicAuthPage.isSuccessMsgDisplayed(), "Message is not displayed");
    }
}

package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.HasAuthentication;
import org.openqa.selenium.UsernameAndPassword;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class BasicAuthTest extends BaseTest {
    private final By BASIC_AUTH = By.linkText("Basic Auth");
    private final By SUCCESS_AUTH = By.xpath("//p[contains(text(), 'Congratulations')]");


    //((HasAuthentication) driver).register(UsernameAndPassword.of("admin", "admin"));
    @BeforeMethod
    public void setBasicAuth(){
            HasAuthentication authentication = (HasAuthentication) driver;
            authentication.register(() -> new UsernameAndPassword("admin", "admin"));
    }

    @Test
    public void basicAuthTest() {
        driver.findElement(BASIC_AUTH).click();

        Assert.assertTrue(driver.findElement(SUCCESS_AUTH).isDisplayed(), "Message is not displayed");
    }
}

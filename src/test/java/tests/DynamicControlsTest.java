package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.UUID;

public class DynamicControlsTest extends BaseTest {
    private final By DYNAMIC_CONTROL = By.linkText("Dynamic Controls");
    private final By ENABLE = By.xpath("//form[@id='input-example']/button");
    private final By fieldToWrite = By.xpath("//form[@id='input-example']//input[@type='text']");
    private final String RANDOMTEXT = UUID.randomUUID().toString();
    @Test
    public void dynamicControlsTest() {
        driver.findElement(DYNAMIC_CONTROL).click();
        driver.findElement(ENABLE).click();
        wait.until(ExpectedConditions.elementToBeClickable(fieldToWrite));
        Assert.assertTrue(driver.findElement(fieldToWrite).isEnabled(), "Field is not enabled");

        driver.findElement(fieldToWrite).sendKeys(RANDOMTEXT);

        Assert.assertEquals(driver.findElement(fieldToWrite).getAttribute("value"), RANDOMTEXT, "Not expected text");

    }
}

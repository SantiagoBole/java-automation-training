package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;


public class MultipleWindowsTest extends BaseTest {
    private final By MULTIPLE_WINDOWS_LINK_LOC = By.linkText("Multiple Windows");
    private final By CLICK_HERE_LINK_LOC = By.linkText("Click Here");
    private final By newWindowText = By.className("example");
    @Test
    public void multipleWindowsTest() {
        driver.findElement(MULTIPLE_WINDOWS_LINK_LOC).click();

        driver.findElement(CLICK_HERE_LINK_LOC).click();
        Assert.assertTrue(wait.until(ExpectedConditions.numberOfWindowsToBe(2)), "New window is not opened");
        String currentWindow = driver.getWindowHandle();

        for(String window : driver.getWindowHandles()){
            if(!window.equals(currentWindow))
            {
                driver.switchTo().window(window);
                break;
            }
        }
        Assert.assertTrue(driver.findElement(newWindowText).getText().contains("New Window"));
        // Switch to New Window and check new window text
    }
}

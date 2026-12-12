package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FramesTest extends BaseTest {
    private final By FRAMES_LINK_LOC = By.linkText("Frames");
    private final By NESTED_FRAMES_LINK_LOC = By.linkText("Nested Frames");
    private final By bodyLocator = By.xpath("//body");
    @Test
    public void nestedFramesTest() {
        driver.findElement(FRAMES_LINK_LOC).click();
        driver.findElement(NESTED_FRAMES_LINK_LOC).click();

        // Switch to Left Frame
        driver.switchTo().frame("frame-top");
        driver.switchTo().frame("frame-left");
        // Check Left frame text
        Assert.assertEquals(driver.findElement(bodyLocator).getText(), "LEFT");
        // Switch to Right Frame
        driver.switchTo().defaultContent();
        driver.switchTo().frame("frame-top");
        driver.switchTo().frame("frame-right");
        // Check Right frame text
        Assert.assertEquals(driver.findElement(bodyLocator).getText(), "RIGHT");
    }
}

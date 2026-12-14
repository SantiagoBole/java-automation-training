package tests;

import constants.MainPageNavigation;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.frames.FramesPage;
import pages.frames.NestedFramesPage;

public class NestedFramesTest extends BaseTest {
    private final FramesPage framesPage = new FramesPage();
    private final NestedFramesPage nestedFramesPage = new NestedFramesPage();

    public static final String LEFT_FRAME_TEXT = "LEFT";
    public static final String RIGHT_FRAME_TEXT = "RIGHT";

    @Test
    public void testNestedFrames() {
        mainPage.clickNavigationLink(MainPageNavigation.FRAMES);
        framesPage.clickNestedFramesLink();
        Assert.assertEquals(nestedFramesPage.getLeftFrameText(), LEFT_FRAME_TEXT, "Left Frame text is not correct");
        Assert.assertEquals(nestedFramesPage.getRightFrameText(), RIGHT_FRAME_TEXT, "Right Frame text is not correct");
    }
}

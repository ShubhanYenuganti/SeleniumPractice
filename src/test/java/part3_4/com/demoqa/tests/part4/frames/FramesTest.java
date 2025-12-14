package part3_4.com.demoqa.tests.part4.frames;

import org.testng.annotations.Test;
import part3_4.com.demoqa.base.BaseTest;
import org.testng.Assert;
@Test
public class FramesTest extends BaseTest {

    public void testFramesBigBox() {
        var framesPage = homePage.goToAlertsFrameWindows().clickFrames();

        String actualBigBoxText = framesPage.getTextInBigFrame();
        String expectedBigBoxText = "This is a sample page";

        Assert.assertTrue(actualBigBoxText.equals(expectedBigBoxText), "\n Actual & Expected Big Box Text do not match!\n");

        String actualHeaderText = framesPage.getHeaderFramesText();
        String expectedHeaderText = "Frames";
        
        Assert.assertTrue(actualHeaderText.equals(expectedHeaderText), "\n Actual & Expected Header Text do not match!\n");
    } 
    
    public void testFramesSmallBox() {
        var framesPage = homePage.goToAlertsFrameWindows().clickFrames();
        String actualSmallBoxText = framesPage.getTextinSmallFrameByWebElement();
        String expectedSmallBoxText = "This is a sample page";
        Assert.assertTrue(actualSmallBoxText.equals(expectedSmallBoxText), "\n Actual & Expected Small Box Text do not match!\n");

        String actualHeaderText = framesPage.getHeaderFramesText();
        String expectedHeaderText = "Frames";
        Assert.assertTrue(actualHeaderText.equals(expectedHeaderText), "\n Actual & Expected Header Text do not match!\n");
    }
}

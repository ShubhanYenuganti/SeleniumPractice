package part3_4.com.demoqa.tests.part4.windows;

import part3_4.com.demoqa.base.BaseTest;

import static utilities.GetUtility.getURL;

import org.testng.annotations.Test;

import org.testng.Assert;

public class WindowsTest extends BaseTest {
    @Test
    public void testNewWindowURL() {
        var windowsPage = homePage.goToAlertsFrameWindows().clickBrowserWindows();
        windowsPage.clickWindowButton();
        windowsPage.switchToNewWindow();

        String actualURL = getURL();
        String expectedURL = "https://demoqa.com/sample";

        Assert.assertTrue(actualURL.contains(expectedURL),
                "The URL of the new window does not contain the expected text. \nExpected to contain: "
                        + expectedURL + "\nActual URL: " + actualURL);
    }
    
}

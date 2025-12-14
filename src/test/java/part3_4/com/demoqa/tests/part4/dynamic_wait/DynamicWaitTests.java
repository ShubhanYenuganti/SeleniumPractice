package part3_4.com.demoqa.tests.part4.dynamic_wait;

import part3_4.com.demoqa.base.BaseTest;
import org.testng.annotations.Test;
import org.testng.Assert;

public class DynamicWaitTests extends BaseTest {
    // @Test
    // public void testVisibleAfterButtonText() {
    //     var dynamicPropertiesPage = homePage.goToElements().clickDynamicProperties();

    //     String expected = "Visible After 5 Seconds";
    //     String actual = dynamicPropertiesPage.getNameOfVisibleAfterButton();

    //     Assert.assertTrue(expected.equals(actual),
    //             "The text of the 'Visible After' button does not match the expected text.\nExpected: "
    //                     + expected + "\nActual: " + actual);
    // }

    @Test
    public void testProgressBar() {
        var progressBarPage = homePage.goToWidgets().clickProgressBar();
        progressBarPage.clickStartStopButton();

        String expectedProgress = "100%";
        String actualProgress = progressBarPage.getProgressBarValue();

        Assert.assertTrue(expectedProgress.equals(actualProgress),
                "The progress bar value does not match the expected value after clicking start.\nExpected: "
                        + expectedProgress + "\nActual: " + actualProgress);
    }
}

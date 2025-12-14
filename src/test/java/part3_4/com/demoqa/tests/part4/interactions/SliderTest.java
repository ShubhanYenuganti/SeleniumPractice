package part3_4.com.demoqa.tests.part4.interactions;

import part3_4.com.demoqa.base.BaseTest;

import org.testng.Assert;
import org.testng.annotations.Test;

public class SliderTest extends BaseTest{
    @Test
    public void testSliderResult() {
        int x = 180;
        int y = 0;
        var sliderPage = homePage.goToWidgets().clickSlider();
        sliderPage.moveSlider(x, y);

        String actualValue = sliderPage.getSliderValue();
        String expectedValue = "86";

        Assert.assertTrue(actualValue.equals(expectedValue), "Slider value should be: " + expectedValue + " but found: " + actualValue);
    }
}

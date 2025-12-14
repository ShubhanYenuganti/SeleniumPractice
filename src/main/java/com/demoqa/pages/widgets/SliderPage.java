package com.demoqa.pages.widgets;

import org.openqa.selenium.*;

import static utilities.ActionsUtility.*;

public class SliderPage extends WidgetsPage {
    private By sliderItem = By.xpath("//div[@id='sliderContainer']//input[@type='range']");

    private By sliderValue = By.id("sliderValue");

    public void moveSlider(int x, int y) {
        dragAndDropBy(find(sliderItem), x, y);
    }

    public String getSliderValue() {
        String value = find(sliderValue).getAttribute("value");
        System.out.println("Slider value is: " + value);
        return value;
    }
}

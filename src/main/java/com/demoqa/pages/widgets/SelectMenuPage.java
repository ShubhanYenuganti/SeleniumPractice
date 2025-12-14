package com.demoqa.pages.widgets;

import static utilities.JavaScriptUtility.*;
import static utilities.DropDownUtility.*;

import java.util.List;

import org.openqa.selenium.By;

public class SelectMenuPage extends WidgetsPage {
    private By standardMultiSelect = By.id("cars");

    public void selectStandardMulti(String text) {
        scrollToElementJS(standardMultiSelect);
        selectByVisibleText(standardMultiSelect, text);
    }

    public void selectStandardMulti(int index) {
        scrollToElementJS(standardMultiSelect);
        selectByIndex(standardMultiSelect, index);
    }

    public void deselectStandardMulti(String value) {
        scrollToElementJS(standardMultiSelect);
        deselectByValue(standardMultiSelect, value);
    }

    public List<String> getAllSelectedStandardMultiOptions() {
        scrollToElementJS(standardMultiSelect);
        return getAllSelectedOptions(standardMultiSelect);
    }

}

package com.demoqa.pages.elements;

import org.openqa.selenium.By;

import static utilities.GetUtility.*;
import static utilities.WaitUtility.*;

public class DynamicPropertiesPage extends ElementsPage {
    private By visibleButton = By.id("visibleAfter");

    public String getNameOfVisibleAfterButton() {
        explicitWaitUntilVisible(visibleButton, 5);
        String visibleText = getText(visibleButton);
        System.out.println("Text of Visible After Button: " + visibleText);
        return visibleText;
    }
}

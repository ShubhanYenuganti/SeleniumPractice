package com.demoqa.pages.widgets;

import static utilities.GetUtility.*;
import static utilities.JavaScriptUtility.*;
import static utilities.WaitUtility.*;


import org.openqa.selenium.*;

public class ProgressBarPage extends WidgetsPage {
    private By startStopButton = By.id("startStopButton");
    private By resetButton = By.id("resetButton"); // Initially shows start stop, then reset after completion of progress bar

    private By progressBarValue = By.xpath("//div[@id='progressBar']//div[@aria-valuenow='100']");

    public void clickStartStopButton() {
        scrollToElementJS(startStopButton);
        click(startStopButton);
    }

    public String getProgressBarValue() {
        fluentWaitUntilVisible(30, progressBarValue);
        scrollToElementJS(progressBarValue);
        return getText(progressBarValue);
    }

}

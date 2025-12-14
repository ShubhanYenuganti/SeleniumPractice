package com.demoqa.pages.alerts_frames_windows;

import com.demoqa.pages.HomePage;

import static utilities.JavaScriptUtility.scrollToElementJS;

import org.openqa.selenium.By;

public class AlertsFramesWindowsPage extends HomePage {
    private By modalDialogsMenuItem = By.xpath("//li[@id='item-4']//span[text()='Modal Dialogs']");
    private By alertsItem = By.xpath("//li[@id='item-1']/span[text()='Alerts']");
    private By framesItem = By.xpath("//li[@id='item-2']//span[text()='Frames']");
    private By windowsItem = By.xpath("//li[@id='item-0']//span[text()='Browser Windows']");

    public ModalDialogsPage clickModalDialogs() {
        scrollToElementJS(modalDialogsMenuItem);
        click(modalDialogsMenuItem);
        return new ModalDialogsPage();
    }

    public AlertsPage clickAlerts() {
        scrollToElementJS(alertsItem);
        click(alertsItem);
        return new AlertsPage();
    }

    public FramesPage clickFrames() {
        scrollToElementJS(framesItem);
        click(framesItem);
        return new FramesPage();
    }

    public BrowserWindowPage clickBrowserWindows() {
        scrollToElementJS(windowsItem);
        click(windowsItem);
        return new BrowserWindowPage();
    }
}

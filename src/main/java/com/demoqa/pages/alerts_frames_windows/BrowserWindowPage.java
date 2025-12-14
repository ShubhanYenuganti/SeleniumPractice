package com.demoqa.pages.alerts_frames_windows;

import static utilities.JavaScriptUtility.scrollToElementJS;
import static utilities.SwitchToUtility.switchToWindow;
import static utilities.GetUtility.*;


import org.openqa.selenium.By;
import java.util.Set;

public class BrowserWindowPage extends AlertsFramesWindowsPage {
    private By newWindowButton = By.id("windowButton");

    public void clickWindowButton() {
        scrollToElementJS(newWindowButton);
        click(newWindowButton);
    }

    public void switchToNewWindow() {
        // Step 1 : Get the current window handle
        String currentHandle = getWindowHandle();
        System.out.println("Current Window Handle: " + currentHandle);
        // Step 2: Get all Window Handles
        Set<String> allHandles = getWindowHandles();
        for (String handle : allHandles) {
            System.out.println("Available Window Handle: " + handle);
        }
        // Step 3: Switch to the New Window Using the Window Handle
        for (String handle : allHandles) {
            if (handle.equals(currentHandle)) {
                System.out.println("Staying in the Current Window with Handle: " + handle);
            }
            else {
                switchToWindow(handle);
                System.out.println("Switched to New Window with Handle: " + handle);
                break;
            }
        }
    }

}

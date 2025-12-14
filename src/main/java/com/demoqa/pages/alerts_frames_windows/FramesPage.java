package com.demoqa.pages.alerts_frames_windows;

import static utilities.SwitchToUtility.*;


import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class FramesPage extends AlertsFramesWindowsPage {
    private By textInFrame = By.id("sampleHeading");
    private By framesHeader = By.xpath("//div[@id='framesWrapper']//h1[text()='Frames']");

    private By iFrameSmallBoxWebElement = By.xpath("//div[@id='frame2Wrapper']/iframe");

    private String iFrameBigBox = "frame1";

    private int indexIFrameSmallBox = 3;

    public String getTextInBigFrame() {
        switchToFrameString(iFrameBigBox);
        String bigFrameText = find(textInFrame).getText();
        System.out.println("Text in Big Frame: " + bigFrameText);
        switchToDefaultContent();
        return bigFrameText;
    }

    public String getTextinSmallFrame() {
        switchToFrameIndex(indexIFrameSmallBox);
        String smallFrameText = find(textInFrame).getText();
        System.out.println("Text in Small Frame: " + smallFrameText);
        switchToDefaultContent();
        return smallFrameText;
    }

    public String getTextinSmallFrameByWebElement() {
        WebElement smallIFrameElement = find(iFrameSmallBoxWebElement);
        switchToFrameWebElement(smallIFrameElement);
        String smallFrameText = find(textInFrame).getText();
        System.out.println("Text in Small Frame (By WebElement): " + smallFrameText);
        switchToDefaultContent();
        return smallFrameText;
    }

    public String getHeaderFramesText() {
        switchToDefaultContent();
        return find(framesHeader).getText();
    }
}

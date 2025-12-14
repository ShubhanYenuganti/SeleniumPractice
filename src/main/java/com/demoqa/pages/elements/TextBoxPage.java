package com.demoqa.pages.elements;

import static utilities.JavaScriptUtility.scrollToElementJS;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import static utilities.ActionsUtility.sendKeys;

public class TextBoxPage extends ElementsPage {
    private By fullNameInput = By.id("userName");

    private By nameOutput = By.xpath("//div[@id='output']//p[@id='name']");
    private By emailOutput = By.xpath("//div[@id='output']//p[@id='email']");
    private By addressOutput = By.xpath("//div[@id='output']//p[@id='currentAddress']");
    private By permanentAddressOutput = By.xpath("//div[@id='output']//p[@id='permanentAddress']"); 

    public void setFullName(String fullName) {
        scrollToElementJS(fullNameInput);
        sendKeys(find(fullNameInput), Keys.chord(fullName));
    }

    public void setEmail(String email) {
        setFullName(Keys.chord(Keys.TAB, email));
    }

    public void setAddress(String address) {
        setEmail(Keys.chord(Keys.TAB, address));
    }

    public void setPermanentAddress(String permanentAddress) {
        setAddress(Keys.chord(Keys.TAB, permanentAddress));
    }

    public void submitForm() {
        setPermanentAddress(Keys.chord(Keys.TAB, Keys.ENTER));
    }

    public String getNameOutput() {
        return find(nameOutput).getText();
    }

    public String getEmailOutput() {
        return find(emailOutput).getText();
    }

    public String getAddressOutput() {
        return find(addressOutput).getText(); 
    }
    
    public String getPermanentAddressOutput() {
        return find(permanentAddressOutput).getText(); 
    }
}

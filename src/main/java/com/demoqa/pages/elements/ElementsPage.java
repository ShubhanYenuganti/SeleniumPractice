package com.demoqa.pages.elements;

import com.demoqa.pages.HomePage;

import static utilities.JavaScriptUtility.scrollToElementJS;

import org.openqa.selenium.By;
import org.w3c.dom.Text;

public class ElementsPage extends HomePage {
    private By webTablesItem = By.xpath("//li[@id='item-3']//span[text()='Web Tables']");
    private By linksItem = By.xpath("//li[@id='item-5']//span[text()='Links']");

    private By dynamicPropertiesItem = By.xpath("//li[@id='item-8']//span[text()='Dynamic Properties']");
    
    private By textBox = By.xpath("//li[@id='item-0']//span[text()='Text Box']");

    public WebTablesPage clickWebTables() {
        click(webTablesItem);
        return new WebTablesPage();
    }

    public LinksPage clickLinks() {
        click(linksItem);
        return new LinksPage();
    }

    public DynamicPropertiesPage clickDynamicProperties() {
        scrollToElementJS(dynamicPropertiesItem);
        click(dynamicPropertiesItem);
        return new DynamicPropertiesPage();
    }

    public TextBoxPage clickTextBox() {
        scrollToElementJS(textBox);
        click(textBox);
        return new TextBoxPage();
    }
}

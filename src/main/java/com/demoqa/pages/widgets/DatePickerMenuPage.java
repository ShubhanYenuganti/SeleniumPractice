package com.demoqa.pages.widgets;

import static utilities.DropDownUtility.selectByVisibleText;
import static utilities.JavaScriptUtility.scrollToElementJS;

import org.openqa.selenium.By;

import utilities.DropDownUtility.*;

public class DatePickerMenuPage extends WidgetsPage {
    private By selectDateField = By.id("datePickerMonthYearInput");
    private By monthDropDown = By.className("react-datepicker__month-select");
    private By yearDropDown = By.cssSelector(".react-datepicker__year-select");
    

    private By dayValue(String day) {
        return By.xpath("//div[contains(@class, 'react-datepicker__day react-datepicker__day--')][text()='" + day + "']");
    }

    public void clickDay(String day) {
        By dayLocator = dayValue(day);
        scrollToElementJS(dayLocator);
        click(dayLocator);
    }

    public boolean isDayInMonth(String day) {
        By dayLocator = dayValue(day);
        return find(dayLocator).isDisplayed();
    }

    public void clickSelectDate() {
        scrollToElementJS(selectDateField);
        click(selectDateField);
    }

    public String getDate() {
        return find(selectDateField).getAttribute("value");
    }

    public void selectMonth(String month) {
        scrollToElementJS(monthDropDown);
        selectByVisibleText(monthDropDown, month);
    }

    public void selectYear(String year) {
        scrollToElementJS(yearDropDown);
        selectByVisibleText(yearDropDown, year);
    }
}

package utilities;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;
import org.openqa.selenium.WebElement;

public class DropDownUtility extends Utility {
    private static Select findDropDown(By locator) {
        return new Select(driver.findElement(locator));
    }

    public static void selectByVisibleText(By locator, String text) {
        findDropDown(locator).selectByVisibleText(text);
    }

    public static void selectByIndex(By locator, int index) {
        findDropDown(locator).selectByIndex(index);
    }

    public static void selectByValue(By locator, String value) {
        findDropDown(locator).selectByValue(value);
    }

    public static void deselectByValue(By locator, String value) {
        findDropDown(locator).deselectByValue(value);
    }

    public static List<String> getAllSelectedOptions(By locator) {
        List<WebElement> selectedElements = findDropDown(locator).getAllSelectedOptions();
        List<String> selectedOptions = new ArrayList<>();
        for (WebElement element : selectedElements) {
            selectedOptions.add(element.getText());
        }
        return selectedOptions;
    }
}

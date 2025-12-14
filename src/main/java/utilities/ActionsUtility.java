package utilities;

import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.WebElement;

public class ActionsUtility extends Utility{
    private static Actions act() {
        return new Actions(driver);
    }

    public static void dragAndDropBy(WebElement sliderItem, int x, int y) {
        Actions act = act();
        act.dragAndDropBy(sliderItem, x, y);
        act.perform(); // buiild.perform() chained together
    }

    public static void sendKeys(WebElement element, CharSequence... keys) {
        Actions act = act();
        act.sendKeys(element, keys);
        act.perform();
    }
}

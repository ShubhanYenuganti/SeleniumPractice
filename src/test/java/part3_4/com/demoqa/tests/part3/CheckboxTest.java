package part3_4.com.demoqa.tests.part3;

import org.testng.annotations.Test;
import part3_4.com.demoqa.base.BaseTest;
import org.testng.Assert;

public class CheckboxTest extends BaseTest {

    @Test
    public void testCheckboxSelection() {
        var checkboxPage = homePage.goToForms().clickPracticeForm();
        checkboxPage.clickSportsCheckbox();
        checkboxPage.clickReadingCheckbox();
        checkboxPage.clickMusicCheckbox();
        checkboxPage.unclickReadingCheckbox();

        Assert.assertFalse(checkboxPage.isReadingSelected(), "\nReading Checkbox is Still Selected\n");
    }

}

package part3_4.com.demoqa.tests.part3.forms;

import part3_4.com.demoqa.base.BaseTest;
import org.testng.annotations.Test;
import org.testng.Assert;

public class RadioButtonTest extends BaseTest {

    @Test
    public void testRadioButton() {
        var radioButtonPage = homePage.goToForms().clickPracticeForm();
        radioButtonPage.clickFemaleRadioButton();
        boolean isFemaleRadioButtonSelected = radioButtonPage.isFemaleSelected();
        Assert.assertTrue(isFemaleRadioButtonSelected, "\nFemale Radio Button is Not Selected\n");
    }
}

package part3_4.com.demoqa.tests.part3.widgets;

import org.testng.annotations.Test;

import part3_4.com.demoqa.base.BaseTest;

import java.util.List;

import org.testng.Assert;

public class SelectDropDownTests extends BaseTest{

    @Test
    public void testMultiSelectDropDown() {
        var selectDropDownPage = homePage.goToWidgets().clickSelectMenu();
        selectDropDownPage.selectStandardMulti("Volvo");
        selectDropDownPage.selectStandardMulti(1);
        selectDropDownPage.selectStandardMulti(3);
        selectDropDownPage.selectStandardMulti("Opel");
        selectDropDownPage.deselectStandardMulti("saab");
        List<String> actualSelectedOptions = selectDropDownPage.getAllSelectedStandardMultiOptions();
        Assert.assertTrue(actualSelectedOptions.contains("Volvo") &&
                actualSelectedOptions.contains("Opel") &&
                actualSelectedOptions.contains("Audi"), "\nSelected Options are Incorrect\n");

    }
}

package part3_4.com.demoqa.tests.part3.widgets;

import part3_4.com.demoqa.base.BaseTest;
import org.testng.annotations.Test;
import org.testng.Assert;

public class DateTest extends BaseTest {
    @Test
    public void testSelectingDate() {
        String month = "December";
        String day = "31";
        String year = "2034";

        var datePickerPage = homePage.goToWidgets().clickDatePicker();
        datePickerPage.clickSelectDate();
        datePickerPage.selectMonth(month);
        datePickerPage.selectYear(year);
        datePickerPage.clickDay(day);

        String actualDate = datePickerPage.getDate();
        String expectedDate = "12/31/2034";
        Assert.assertTrue(actualDate.equals(expectedDate), "\nSelected Date is Incorrect\n");
    }
}

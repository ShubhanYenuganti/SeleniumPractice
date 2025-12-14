package part3_4.com.demoqa.tests.part3.elements;

import part3_4.com.demoqa.base.BaseTest;

import org.testng.Assert;
import org.testng.annotations.Test;

public class WebTableTest extends BaseTest {

    @Test
    public void testWebTable() {
        var webTablesPage = homePage.goToElements().clickWebTables();
        webTablesPage.clickEdit("alden@example.com");
        webTablesPage.setAge("34");
        webTablesPage.clickSubmitButton();
        String actualAge = webTablesPage.getTableAge("alden@example.com");
        String expectedAge = "34";
        Assert.assertEquals(actualAge, expectedAge, "\nAge did not update correctly in the web table\n");
    }
}

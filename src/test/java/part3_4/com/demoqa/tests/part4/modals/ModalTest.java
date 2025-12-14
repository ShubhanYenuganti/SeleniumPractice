package part3_4.com.demoqa.tests.part4.modals;

import part3_4.com.demoqa.base.BaseTest;

import org.testng.Assert;
import org.testng.annotations.Test;


public class ModalTest extends BaseTest {
    @Test
    public void testModalDialog() {
        var modalPage = homePage.goToAlertsFrameWindows().clickModalDialogs();
        modalPage.clickSmallModalButton();
        String actualText = modalPage.getSmallModalText();
        Assert.assertTrue(actualText.contains("small modal"), "\n The message does not contain 'small modal'\n");
        modalPage.clickCloseButton();
    }
}

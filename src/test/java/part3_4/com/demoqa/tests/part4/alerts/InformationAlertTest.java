package part3_4.com.demoqa.tests.part4.alerts;

import org.testng.Assert;
import org.testng.annotations.*;

import part3_4.com.demoqa.base.BaseTest;
import static utilities.SwitchToUtility.*;

@Test
public class InformationAlertTest extends BaseTest {
    public void testInformationAlert() {
        var alertsPage = homePage.goToAlertsFrameWindows().clickAlerts();
        alertsPage.clickInformationAlertButton();

        String expectedAlertText = "You clicked a button";

        Assert.assertTrue(expectedAlertText.equals(getAlertText()), "\nActual & Expected Messages do not match\n");

        acceptAlert();
    }

    public void testConfirmationAlert() {
        var alertsPage = homePage.goToAlertsFrameWindows().clickAlerts();
        alertsPage.clickConfirmationAlertButton();

        dismissAlert();

        String expectedConfirmationResult = "You selected Cancel";
        String actualConfirmationResult = alertsPage.getConfirmationResult();

        Assert.assertTrue(expectedConfirmationResult.equals(actualConfirmationResult), "\n Actual & expected dismiss messages do not match!");
    }

    public void testPromptAlert() {
        String alertText = "Selenium With Java";
        var alertsPage = homePage.goToAlertsFrameWindows().clickAlerts();
        alertsPage.clickPromptAlertButton();
        setAlertText(alertText);

        acceptAlert();

        String expectedResult = "You entered " + alertText;
        String actualResult = alertsPage.getPromptResult();

        Assert.assertTrue(expectedResult.equals(actualResult), "\n Actual & expected prompt result aren't equal!\n");
    }

}


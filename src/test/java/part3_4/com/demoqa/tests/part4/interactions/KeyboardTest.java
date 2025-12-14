package part3_4.com.demoqa.tests.part4.interactions;

import part3_4.com.demoqa.base.BaseTest;
import org.testng.annotations.Test;

import org.testng.Assert;


public class KeyboardTest extends BaseTest {
    @Test
    public void testApplicationUsingKeyboard() {
        String expectedFullName = "John Doe";
        String expectedEmail = "john.doe@example.com";
        String expectedAddress = "123 Main St, Anytown, USA";
        String expectedPermanentAddress = "456 Elm St, Othertown, USA";


        var textBoxPage = homePage.goToElements().clickTextBox();
        textBoxPage.setFullName(expectedFullName);
        textBoxPage.setEmail(expectedEmail);
        textBoxPage.setAddress(expectedAddress);
        textBoxPage.setPermanentAddress(expectedPermanentAddress);

        textBoxPage.submitForm();
        
        String actualFullName = textBoxPage.getNameOutput();
        String actualEmail = textBoxPage.getEmailOutput();
        String actualAddress = textBoxPage.getAddressOutput();
        String actualPermanentAddress = textBoxPage.getPermanentAddressOutput();
        
        Assert.assertTrue(actualFullName.contains(expectedFullName) && 
                          actualEmail.contains(expectedEmail) &&
                          actualAddress.contains(expectedAddress) &&
                          actualPermanentAddress.contains(expectedPermanentAddress),
                          "The submitted data does not match the expected values. The expected values are: " +
                          expectedFullName + ", " + expectedEmail + ", " + expectedAddress + ", " + expectedPermanentAddress +
                          " but the actual values are: " +
                          actualFullName + ", " + actualEmail + ", " + actualAddress + ", " + actualPermanentAddress);
    }
}

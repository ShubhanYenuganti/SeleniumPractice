package part3_4.com.demoqa.tests.part3;

import org.testng.Assert;

import part3_4.com.demoqa.base.BaseTest;
import org.testng.annotations.Test;

public class LinksTest extends BaseTest {
    @Test
    public void testLinks() {
        var linksPage = homePage.goToElements().clickLinks();
        linksPage.clickBadRequestLink();
        String actualResponse = linksPage.getResponse();
        Assert.assertTrue(actualResponse.contains("400") && actualResponse.contains("Bad Request"), "\nResponse for Bad Request Link is Incorrect\n");
    }
}

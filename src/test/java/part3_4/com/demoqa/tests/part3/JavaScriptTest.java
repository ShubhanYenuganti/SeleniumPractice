package part3_4.com.demoqa.tests.part3;

import part3_4.com.demoqa.base.BaseTest;
import org.testng.annotations.Test;

public class JavaScriptTest extends BaseTest {

    @Test
    public void testScrollingToElement() {
        homePage.goToForms();
    }
}

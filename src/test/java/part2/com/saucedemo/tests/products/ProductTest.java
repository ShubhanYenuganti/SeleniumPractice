package part2.com.saucedemo.tests.products;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.saucedemo.pages.ProductsPage;
import part2.com.saucedemo.base.BaseTest;

public class ProductTest extends BaseTest {
    @Test
    public void testProductsHeaderisDisplayed() {
        ProductsPage productsPage = loginPage.logIntoApplication("standard_user", "secret_sauce");
        Assert.assertTrue((productsPage.isProductsHeaderDisplayed()));
    }
}

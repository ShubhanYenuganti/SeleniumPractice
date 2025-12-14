package part3_4.com.demoqa.base;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import static com.base.BasePage.delay;
import static utilities.Utility.setUtilityDriver;

import com.base.BasePage;
import com.demoqa.pages.HomePage;

import java.io.File;
import java.io.IOException;
import org.openqa.selenium.io.FileHandler;

public class BaseTest {
    private WebDriver driver;
    protected BasePage basePage;
    protected HomePage homePage;

    private String DEMOQA_URL = "https://demoqa.com/";

    @BeforeClass
    public void setup() {
        // Initialize WebDriver and navigate to URL
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(DEMOQA_URL);
        // Instantiate BasePage and set driver
        basePage = new BasePage();
        basePage.setDriver(driver);
        // Set utilities
        setUtilityDriver();
        // Instantiate HomePage and set driver
        homePage = new HomePage();
        homePage.setDriver(driver);
    }

    @BeforeMethod
    public void loadApplication() {
        driver.get(DEMOQA_URL);
        basePage = new BasePage();
        basePage.setDriver(driver);
        homePage = new HomePage();
        homePage.setDriver(driver);
    }

    @AfterMethod
    public void takeFailedResultScreenshot(ITestResult testResult) {
        if (ITestResult.FAILURE == testResult.getStatus()) {
            TakesScreenshot screenshot = (TakesScreenshot) driver;
            File source = screenshot.getScreenshotAs(OutputType.FILE);
            File destination = new File(System.getProperty("user.dir") + 
                "/resources/screenshots/(" + 
                java.time.LocalDate.now() + 
                testResult.getName() + 
                ").png");
            try {
                FileHandler.copy(source, destination);
            } catch (IOException e) {
                throw new RuntimeException(e);
            };
            System.out.println("Screenshot located at: " + destination);
        }

    }

    @AfterClass
    public void tearDown() {
        delay(3000);
        driver.quit();
    }
}

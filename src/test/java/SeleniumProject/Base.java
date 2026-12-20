
package SeleniumProject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;

public class Base {

    protected static WebDriver driver;

    @BeforeSuite
    public void setUp() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        System.out.println("Chrome browser launched successfully.");
    }

    @AfterSuite
    public void tearDown() {

        if (driver != null) {
            driver.quit();

            System.out.println("Browser closed after all tests.");
        }
    }
}

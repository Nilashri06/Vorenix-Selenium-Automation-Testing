
package SeleniumProject;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Tests extends Base {

    @Test(priority = 1)
    public void verifyHomePageLoads() {

        driver.get("http://localhost:5173/");

        String actualTitle = driver.getTitle();

        Assert.assertEquals(actualTitle, "Vorenix");

        System.out.println("TC_001: Homepage loaded successfully.");
    }

    @Test(priority = 2)
    public void verifyPageRefresh() {

        driver.navigate().refresh();

        Assert.assertTrue(
            driver.getCurrentUrl().contains("localhost:5173")
        );

        Assert.assertEquals(driver.getTitle(), "Vorenix");

        System.out.println("TC_002: Page refresh successful.");
    }

    @Test(priority = 3)
    public void verifyPageNavigation() {

        driver.navigate().refresh();

        String currentURL = driver.getCurrentUrl();

        Assert.assertTrue(
            currentURL.contains("localhost:5173")
        );

        System.out.println("TC_003: Page navigation successful.");
    }

    @Test(priority = 4)
    public void verifyWebsiteURL() {

        String actualURL = driver.getCurrentUrl();

        Assert.assertTrue(
            actualURL.equals("http://localhost:5173/")
        );

        System.out.println("TC_004: Website URL verified successfully.");
    }

    @Test(priority = 5)
    public void verifyPageTitle() {

        String actualTitle = driver.getTitle();

        Assert.assertEquals(actualTitle, "Vorenix");

        System.out.println("TC_005: Page title verified successfully.");
    }

    @Test(priority = 6)
    public void verifyHomepageContent() {

        String pageSource = driver.getPageSource();

        Assert.assertTrue(
            pageSource.contains("Vorenix"),
            "Vorenix content was not found on the homepage."
        );

        System.out.println("TC_006: Homepage content verified successfully.");
    }

@Test(priority = 7)
public void verifyHomepageIsDisplayed() {

    Assert.assertTrue(
        driver.findElement(org.openqa.selenium.By.tagName("body")).isDisplayed(),
        "Homepage body is not displayed."
    );

    System.out.println("TC_007: Homepage visibility verified successfully.");
}

}

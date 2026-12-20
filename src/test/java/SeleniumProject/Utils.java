
package SeleniumProject;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Utils {

    // Wait until an element becomes visible
    public static void waitForElement(
            WebDriver driver, WebElement element) {

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(10));

        wait.until(
                ExpectedConditions.visibilityOf(element));
    }

    // Get page title
    public static String getTitle(WebDriver driver) {
        return driver.getTitle();
    }
}

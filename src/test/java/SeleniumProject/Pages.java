
package SeleniumProject;

import org.openqa.selenium.WebDriver;

public class Pages {

    WebDriver driver;

    public Pages(WebDriver driver) {
        this.driver = driver;
    }

    // Open Vorenix homepage
    public void openHomePage() {
        driver.get("http://localhost:5173/");
    }

    // Get website title
    public String getPageTitle() {
        return driver.getTitle();
    }

    // Get current website URL
    public String getCurrentURL() {
        return driver.getCurrentUrl();
    }

    // Refresh website
    public void refreshPage() {
        driver.navigate().refresh();
    }

    // Navigate back
    public void goBack() {
        driver.navigate().back();
    }

    // Navigate forward
    public void goForward() {
        driver.navigate().forward();
    }
}

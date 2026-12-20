
package SeleniumProject;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AppTest {

    @Test
    public void verifyTestNGSetup() {

        System.out.println("Vorenix Testing Project Started Successfully!");

        Assert.assertTrue(true, "TestNG setup failed.");

        System.out.println("TestNG configuration is working correctly.");
    }
}

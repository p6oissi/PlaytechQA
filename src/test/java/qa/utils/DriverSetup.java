package qa.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverSetup {

    public static WebDriver init() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--log-level=3"); // suppress Chrome's debug spam
        return new ChromeDriver(options);
    }

    public static void quit(WebDriver driver) {
        if (driver != null) {
            driver.quit();
        }
    }
}
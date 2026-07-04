package drivers;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;


public class DriverFactory {
    private static WebDriver driver;

    public static WebDriver getDriver() {
         if (driver == null) {

            WebDriverManager.chromedriver()
                    .browserVersion("149")
                    .setup();

            ChromeOptions options = new ChromeOptions();

            options.setBinary(
                "C:\\Program Files\\BraveSoftware\\Brave-Browser\\Application\\brave.exe"
            );

            driver = new ChromeDriver(options);

            driver.manage().window().maximize();
        }

        return driver;
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}

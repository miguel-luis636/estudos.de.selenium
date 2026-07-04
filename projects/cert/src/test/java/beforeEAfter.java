import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;

import config.Config;
import drivers.DriverFactory;

public class beforeEAfter {
    
    private WebDriver driver;

    @BeforeEach
    public void setUp() {
        driver = DriverFactory.getDriver();
    }

    @AfterEach
    public void tearDown() {
        DriverFactory.quitDriver();
    }

    @Test
    public void abrirSite() {
        driver.get(Config.BASE_URL);
        System.out.println("Título da página: " + driver.getTitle());
    }
}

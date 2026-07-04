import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;

import config.Config;
import drivers.DriverFactory;

public class PrimeiroTeste {

    @Test
    public void abrirSite() {
        
        WebDriver driver = DriverFactory.getDriver();
        driver.get(Config.BASE_URL);

        System.out.println("Título da página: " + driver.getTitle());
      
        DriverFactory.quitDriver();
    }
}
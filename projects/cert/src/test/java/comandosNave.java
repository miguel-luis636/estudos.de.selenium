import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;

import config.Config;
import drivers.DriverFactory;

public class comandosNave {
    
    @Test
    public void comandosDeNavegacao() throws InterruptedException {

        WebDriver driver = DriverFactory.getDriver();

        // Abre a página inicial
        driver.get(Config.BASE_URL);

        System.out.println("Título da página:");
        System.out.println(driver.getTitle());

        // Navega para outra página
        driver.navigate().to("https://google.com");

        System.out.println("URL atual:");
        System.out.println(driver.getCurrentUrl());


        // Volta para página anterior
        driver.navigate().back();

    

        // Avança novamente
        driver.navigate().forward();

        // Atualiza página
        driver.navigate().refresh();


        DriverFactory.quitDriver();
    }
}

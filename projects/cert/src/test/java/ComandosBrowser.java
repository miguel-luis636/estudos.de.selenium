import java.time.Duration;
import java.util.Set;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;

import config.Config;
import drivers.DriverFactory;


public class ComandosBrowser {
    @Test
    public void abrirSite() {
        
        WebDriver driver = DriverFactory.getDriver();
        driver.get(Config.BASE_URL);

        System.out.println("Título da página: " + driver.getTitle());
      
        DriverFactory.quitDriver();
    }

    @Test
    public void infoPage() {
        WebDriver driver = DriverFactory.getDriver();
        driver.get(Config.BASE_URL);

        System.out.println("URL atual: " + driver.getCurrentUrl());
        System.out.println("Título da página: " + driver.getTitle());
        System.out.println("Código fonte da página: " + driver.getPageSource());
        System.out.println("Handle da janela: " + driver.getWindowHandle());

        DriverFactory.quitDriver();
    }

    @Test
    public void timeouts() {
        WebDriver driver = DriverFactory.getDriver();

        // Espera implícita: tempo máximo pra localizar elementos antes de lançar exceção
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Espera de carregamento de página
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));

        // Espera de execução de scripts JS assíncronos
        driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(30));

        driver.get(Config.BASE_URL);

        DriverFactory.quitDriver();
    }

    @Test
    public void gerenciamentoDeCookies() {
        WebDriver driver = DriverFactory.getDriver();
        driver.get(Config.BASE_URL);

        // Adicionar cookie
        driver.manage().addCookie(new Cookie("meu_cookie", "valor_teste"));

        // Ler todos os cookies
        Set<Cookie> cookies = driver.manage().getCookies();
        System.out.println("Cookies encontrados: " + cookies.size());

        // Ler cookie específico
        Cookie cookie = driver.manage().getCookieNamed("meu_cookie");
        System.out.println("Valor do cookie: " + (cookie != null ? cookie.getValue() : "não encontrado"));

        // Remover
        driver.manage().deleteCookieNamed("meu_cookie");
        driver.manage().deleteAllCookies();

        DriverFactory.quitDriver();
    }

}

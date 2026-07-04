import java.time.Duration;

import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import drivers.DriverFactory;


public class ComandosWebElement {

    private WebDriver driver;
    private WebDriverWait wait;
    private static final String URL_LOGIN = "https://www.saucedemo.com/";

    @BeforeEach
    public void setUp() {
        driver = DriverFactory.getDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get(URL_LOGIN);
    }

    @AfterEach
    public void tearDown() {
        DriverFactory.quitDriver();
    }

  
    private WebElement esperarElementoVisivel(By seletor) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(seletor));
    }

    @Test
    public void preencherFormularioLogin() {
        WebElement campoUsuario = esperarElementoVisivel(By.id("user-name"));
        WebElement campoSenha = esperarElementoVisivel(By.id("password"));
        WebElement botaoLogin = esperarElementoVisivel(By.id("login-button"));

  
        campoUsuario.sendKeys("standard_user");
        campoSenha.sendKeys("secret_sauce");

        botaoLogin.click();
    }

    @Test
    public void isDisplayedEIsEnabled() {
        WebElement campoUsuario = esperarElementoVisivel(By.id("user-name"));
        WebElement campoSenha = esperarElementoVisivel(By.id("password"));
        WebElement botaoLogin = esperarElementoVisivel(By.id("login-button"));

        System.out.println("Campo usuário visível? " + campoUsuario.isDisplayed());
        System.out.println("Campo senha visível? " + campoSenha.isDisplayed());
        System.out.println("Botão login visível? " + botaoLogin.isDisplayed());

        assertTrue(campoUsuario.isDisplayed());
        assertTrue(campoSenha.isDisplayed());
        assertTrue(botaoLogin.isDisplayed());


        System.out.println("Campo usuário habilitado? " + campoUsuario.isEnabled());
        System.out.println("Campo senha habilitado? " + campoSenha.isEnabled());
        System.out.println("Botão login habilitado? " + botaoLogin.isEnabled());

        assertTrue(campoUsuario.isEnabled());
        assertTrue(campoSenha.isEnabled());
        assertTrue(botaoLogin.isEnabled());
    }
}
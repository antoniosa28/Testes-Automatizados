//Versão Completa

package br.com.exemplo.linkedin.login;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

@DisplayName("Testes Automatizado da Funcionalidade Entrar")
public class LoginCompleted {

    @Test
    @DisplayName("Entrar com um usuário com dados válidos")
    public void testEntrarUsuarioDadosValidos() {
        // Ler credenciais das variáveis de ambiente
        String usuario = System.getenv("LINKEDIN_USER");
        String senha = System.getenv("LINKEDIN_PASS");
        if (usuario == null || senha == null) {
            throw new IllegalStateException("Defina as variáveis de ambiente LINKEDIN_USER e LINKEDIN_PASS");
        }

        WebDriverManager.chromedriver().setup();
        WebDriver navegador = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(navegador, Duration.ofSeconds(15));

        try {
            navegador.get("https://www.linkedin.com/");

            // 1) Clicar em "Entrar" (caso necessário na homepage)
            By linkEntrarBy = By.xpath("//a[normalize-space(text())='Entrar']");
            wait.until(ExpectedConditions.elementToBeClickable(linkEntrarBy)).click();

            // 2) campo id="username")
            By usernameBy = By.id("username");
            wait.until(ExpectedConditions.visibilityOfElementLocated(usernameBy));
            navegador.findElement(usernameBy).clear();
            navegador.findElement(usernameBy).sendKeys(usuario);

            // 3) agora campo id="password")
            By passwordBy = By.id("password");
            wait.until(ExpectedConditions.visibilityOfElementLocated(passwordBy));
            navegador.findElement(passwordBy).clear();
            navegador.findElement(passwordBy).sendKeys(senha);

            // 4) Clicar no botão "Entrar"
            By btnEntrarBy = By.xpath("//button[normalize-space(text())='Entrar']");
            WebElement btnEntrar = wait.until(ExpectedConditions.elementToBeClickable(btnEntrarBy));
            btnEntrar.click();

            // 5) Aguardar critério pós-login
            wait.until(ExpectedConditions.or(
                    ExpectedConditions.urlContains("/feed"),
                    ExpectedConditions.presenceOfElementLocated(By.cssSelector("nav[role='navigation']"))
            ));

            // 6) validação simples
            String currentUrl = navegador.getCurrentUrl();
            Assertions.assertTrue(currentUrl.contains("/feed"), "Esperado estar na /feed após login. URL atual: " + currentUrl);

            System.out.println("Login realizado com sucesso. URL atual: " + currentUrl);
        } catch (Exception e) {
            e.printStackTrace();
            Assertions.fail("Falha teste de login: " + e.getMessage());
        } finally {
            navegador.quit();
        }
    }
}

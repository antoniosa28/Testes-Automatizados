//Primeira Versão

package br.com.exemplo.linkedin.login;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

@DisplayName("Testes Automatizado da Funcionalidade Entrar")
public class LoginUpTests {
    @Test
    @DisplayName("Entrar com um usuário com dados válidos")
    public void tesEntrarUsuarioDadosValidos(){
        // Ler credenciais das variáveis de ambiente
        String usuario = System.getenv("LINKEDIN_USER");
        String senha = System.getenv("LINKEDIN_PASS");
        if (usuario == null || senha == null) {
            throw new IllegalStateException("Defina as variáveis de ambiente LINKEDIN_USER e LINKEDIN_PASS");
        }

        //Abrir Chrome
        WebDriverManager.chromedriver().setup(); //vou comunicar com o Chrome

        WebDriver navegador = new ChromeDriver(); // vou Abrir o Chrome

        //Abrir Site Linkedin
        navegador.get("https://www.linkedin.com/");

        // Clicar no botão que tem ID igual a
        navegador.findElement(By.xpath("//a[normalize-space(text())='Entrar']")).click();

        //NÃO SEGURO
        //id="username"
        navegador.findElement(By.id("username")).sendKeys("exemploemail@gmail.com");

        //NÃO SEGURO
        //id="password"
        navegador.findElement(By.id("password")).sendKeys("senhateste.58");

        navegador.findElement(By.xpath("//button[normalize-space(text())='Entrar']")).click();

    }
}

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class Treinamento {

    @Test
    public void verificarCampoNome() {
        WebDriver driver = new ChromeDriver();
        driver.get("file:///" + System.getProperty("user.dir") + "/src/test/resources/componentes.html");
        driver.findElement(By.id("elementosForm:nome")).sendKeys("Fernando");
        Assertions.assertEquals("Fernando", driver.findElement(By.id("elementosForm:nome")).getAttribute("value"));
        driver.quit();
    }

    @Test
    public void verificarCampoSobrenome() {
        WebDriver driver = new ChromeDriver();
        driver.get("file:///" + System.getProperty("user.dir") + "/src/test/resources/componentes.html");
        driver.findElement(By.id("elementosForm:sobrenome")).sendKeys("Moreno");
        Assertions.assertEquals("Moreno", driver.findElement(By.id("elementosForm:sobrenome")).getAttribute("value"));
        driver.quit();
    }

    @Test
    public void verificarRadioSexo() {
        WebDriver driver = new ChromeDriver();
        driver.get("file:///" + System.getProperty("user.dir") + "/src/test/resources/componentes.html");
        driver.findElement(By.id("elementosForm:sexo:0")).click();
        Assertions.assertTrue(driver.findElement(By.id("elementosForm:sexo:0")).isSelected());
        Assertions.assertEquals("M", driver.findElement(By.id("elementosForm:sexo:0")).getAttribute("value"));
        Assertions.assertFalse(driver.findElement(By.id("elementosForm:sexo:1")).isSelected());
        Assertions.assertEquals("F", driver.findElement(By.id("elementosForm:sexo:1")).getAttribute("value"));
        driver.quit();
    }

    @Test
    public void verificarComidaFavorita() {
        WebDriver driver = new ChromeDriver();
        driver.get("file:///" + System.getProperty("user.dir") + "/src/test/resources/componentes.html");
        driver.findElement(By.id("elementosForm:comidaFavorita:0")).click();
        Assertions.assertEquals("carne",
                driver.findElement(By.id("elementosForm:comidaFavorita:0")).getAttribute("value"));
        driver.findElement(By.id("elementosForm:comidaFavorita:1")).click();
        Assertions.assertEquals("frango",
                driver.findElement(By.id("elementosForm:comidaFavorita:1")).getAttribute("value"));
        driver.findElement(By.id("elementosForm:comidaFavorita:2")).click();
        Assertions.assertEquals("pizza",
                driver.findElement(By.id("elementosForm:comidaFavorita:2")).getAttribute("value"));
        driver.findElement(By.id("elementosForm:comidaFavorita:3")).click();
        Assertions.assertEquals("vegetariano",
                driver.findElement(By.id("elementosForm:comidaFavorita:3")).getAttribute("value"));
        driver.quit();
    }

    @Test
    public void verificarEscolaridadeEscolhida() {
        WebDriver driver = new ChromeDriver();
        driver.get("file:///" + System.getProperty("user.dir") + "/src/test/resources/componentes.html");
        WebElement element = driver.findElement(By.id("elementosForm:escolaridade"));
        Select select = new Select(element);
        select.selectByVisibleText("Mestrado");
        Assertions.assertEquals("Mestrado", select.getFirstSelectedOption().getText());
        driver.quit();
    }

    @Test
    public void verificarValoresComboEscolaridade() {
        WebDriver driver = new ChromeDriver();
        driver.get("file:///" + System.getProperty("user.dir") + "/src/test/resources/componentes.html");
        WebElement element = driver.findElement(By.id("elementosForm:escolaridade"));
        Select select = new Select(element);
        List<WebElement> options = select.getOptions();
        Assertions.assertEquals(8, options.size());

        boolean existe = false;
        for (WebElement option : options) {
            if (option.getText().equals("Superior")) {
                existe = true;
                break;
            }
        }
        Assertions.assertTrue(existe);
        driver.quit();
    }

    @Test
    public void verificarSugestoes() {
        WebDriver driver = new ChromeDriver();
        driver.get("file:///" + System.getProperty("user.dir") + "/src/test/resources/componentes.html");
        driver.findElement(By.id("elementosForm:sugestoes")).sendKeys("Isso é um teste");
        Assertions.assertEquals("Isso é um teste",
                driver.findElement(By.id("elementosForm:sugestoes")).getAttribute("value"));
        driver.quit();
    }

    @Test
    public void verificarBotao() {
        WebDriver driver = new ChromeDriver();
        driver.get("file:///" + System.getProperty("user.dir") + "/src/test/resources/componentes.html");
        WebElement botao = driver.findElement(By.id("buttonSimple"));
        botao.click();
        Assertions.assertEquals("Obrigado!", botao.getAttribute("value"));
        driver.quit();
    }

    @Test
    public void verificarLink() {
        WebDriver driver = new ChromeDriver();
        driver.get("file:///" + System.getProperty("user.dir") + "/src/test/resources/componentes.html");
        driver.findElement(By.linkText("Voltar")).click();
        Assertions.assertEquals("Voltou!", driver.findElement(By.id("resultado")).getText());
        driver.quit();
    }

}

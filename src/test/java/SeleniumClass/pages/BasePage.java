package SeleniumClass.pages;

import SeleniumClass.core.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.TimeoutException;

import java.time.Duration;

public class BasePage {

    protected WebDriver driver;
    private WebDriverWait wait;

    public BasePage() {
        this.driver = DriverFactory.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    protected WebElement esperarElemento(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement esperarElementoClicavel(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected void esperarTextoAparecer(By locator, String textoEsperado) {
        wait.until(ExpectedConditions.textToBePresentInElementLocated(locator, textoEsperado));
    }

    protected void clicar(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    protected void escrever(By locator, String texto) {
        WebElement elemento = esperarElementoClicavel(locator);
        elemento.click();
        elemento.clear();
        elemento.sendKeys(texto);
    }

    protected String obterTexto(By locator) {
        return esperarElemento(locator).getText();
    }

    protected boolean elementoEstaVisivel(By locator) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    protected void esperarPaginaAtiva(String idPagina) {
        wait.until(ExpectedConditions.attributeContains(By.id(idPagina), "class", "active"));
    }

    protected String obterPaginaAtiva() {
        return driver.findElement(By.cssSelector(".page.active")).getAttribute("id");
    }

    

}
package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ConfigReader;

import java.time.Duration;

/**
 * Classe base para todos os Page Objects
 * Centraliza: WebDriverWait, inicialização PageFactory, e operações comuns
 */
public abstract class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;
    protected WebDriverWait waitExplicit;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        int implicitWait = ConfigReader.getInt("implicit.wait");
        int explicitWait = ConfigReader.getInt("explicit.wait");

        this.wait = new WebDriverWait(driver, Duration.ofSeconds(explicitWait));
        this.waitExplicit = new WebDriverWait(driver, Duration.ofSeconds(explicitWait));

        PageFactory.initElements(driver, this);
    }

    /**
     * Aguarda elemento estar visível
     */
    protected void waitForVisibility(WebElement element) {
        wait.until(condition -> element.isDisplayed());
    }

    /**
     * Aguarda elemento estar clicável
     */
    protected void waitForClickability(WebElement element) {
        wait.until(condition -> element.isEnabled() && element.isDisplayed());
    }

    /**
     * Aguarda elemento estar presente
     */
    protected void waitForPresence(WebElement element) {
        wait.until(condition -> element != null);
    }

    /**
     * Limpa e preenche um campo de texto
     */
    protected void fillText(WebElement element, String text) {
        waitForVisibility(element);
        element.clear();
        element.sendKeys(text);
    }

    /**
     * Clica em um elemento com segurança
     */
    protected void safeClick(WebElement element) {
        waitForClickability(element);
        element.click();
    }

    /**
     * Obtém o texto de um elemento
     */
    protected String getText(WebElement element) {
        waitForVisibility(element);
        return element.getText();
    }
}

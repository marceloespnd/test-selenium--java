package utils;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

/**
 * Classe utilitária para ações de UI comuns
 * Centraliza operações com Selenium WebDriver
 */
public class UIActions {

    private final WebDriver driver;
    private final Actions actions;
    private final WebDriverWait wait;

    public UIActions(WebDriver driver) {
        this.driver = driver;
        this.actions = new Actions(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()));
    }

    /**
     * Pressiona a tecla ESC
     */
    public void pressEscape() {
        actions.sendKeys(Keys.ESCAPE).perform();
    }

    /**
     * Pressiona a tecla TAB
     */
    public void pressTab() {
        actions.sendKeys(Keys.TAB).perform();
    }

    /**
     * Pressiona a tecla ENTER
     */
    public void pressEnter() {
        actions.sendKeys(Keys.ENTER).perform();
    }

    /**
     * Faz upload de arquivo
     */
    public void uploadFile(WebElement inputFile, String filePath) {
        wait.until(ExpectedConditions.visibilityOf(inputFile));
        inputFile.sendKeys(filePath);
    }

    /**
     * Aguarda elemento estar visível
     */
    public void waitForElementVisible(By locator) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /**
     * Aguarda elemento estar clicável
     */
    public void waitForElementClickable(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    /**
     * Aguarda elemento estar presente
     */
    public void waitForElementPresent(By locator) {
        wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    /**
     * Aguarda texto estar presente em elemento
     */
    public void waitForTextInElement(WebElement element, String text) {
        wait.until(ExpectedConditions.textToBePresentInElement(element, text));
    }

    /**
     * Scroll para elemento
     */
    public void scrollToElement(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }

    /**
     * Limpa e digita em um campo
     */
    public void clearAndType(WebElement element, String text) {
        wait.until(ExpectedConditions.visibilityOf(element));
        element.click();
        element.sendKeys(Keys.CONTROL + "a");
        element.sendKeys(Keys.DELETE);
        element.sendKeys(text);
    }

    /**
     * Move mouse para elemento
     */
    public void hoverElement(WebElement element) {
        actions.moveToElement(element).perform();
    }

    /**
     * Clica em elemento com Actions
     */
    public void clickElement(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element));
        actions.click(element).perform();
    }

    /**
     * Duplo clique em elemento
     */
    public void doubleClickElement(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element));
        actions.doubleClick(element).perform();
    }

    /**
     * Drag and Drop
     */
    public void dragAndDrop(WebElement source, WebElement target) {
        actions.dragAndDrop(source, target).perform();
    }

    /**
     * Aguarda elemento desaparecer
     */
    public void waitForElementInvisible(By locator) {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    /**
     * Retorna texto de elemento
     */
    public String getElementText(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
        return element.getText();
    }
}
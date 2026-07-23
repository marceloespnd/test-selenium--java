package utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.firefox.*;
import org.openqa.selenium.edge.*;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.time.Duration;

import static utils.Logger.INFO;

/**
 * Factory para criação e gerenciamento de WebDriver
 * Utiliza ThreadLocal para suportar execução paralela
 */
public class DriverFactory {

    private static final ThreadLocal<WebDriver> driverThread = new ThreadLocal<>();

    private DriverFactory() {
    }

    /**
     * Cria nova instância de WebDriver baseado na configuração
     */
    private static WebDriver createDriver() {
        String browser = ConfigReader.get("browser").toLowerCase();
        boolean headless = ConfigReader.getBoolean("headless");
        int implicitWait = ConfigReader.getImplicitWait();

        WebDriver driver = switch (browser) {
            case "chrome" -> initChrome(headless);
            case "firefox" -> initFirefox(headless);
            case "edge" -> initEdge(headless);
            case "safari" -> initSafari();
            default -> throw new RuntimeException("❌ Navegador não suportado: " + browser);
        };

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));
        driver.manage().window().maximize();
        INFO("✓ WebDriver criado para: " + browser + " (headless: " + headless + ")");
        return driver;
    }

    /**
     * Inicializa Chrome WebDriver
     */
    private static WebDriver initChrome(boolean headless) {
        WebDriverManager.chromedriver().browserVersion("latest").setup();
        ChromeOptions options = new ChromeOptions();
        if (headless) {
            options.addArguments("--headless=new");
        }
        options.addArguments("--start-maximized");
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        options.setExperimentalOption("useAutomationExtension", false);
        return new ChromeDriver(options);
    }

    /**
     * Inicializa Firefox WebDriver
     */
    private static WebDriver initFirefox(boolean headless) {
        WebDriverManager.firefoxdriver().browserVersion("latest").setup();
        FirefoxOptions options = new FirefoxOptions();
        if (headless) {
            options.addArguments("--headless");
        }
        WebDriver driver = new FirefoxDriver(options);
        driver.manage().deleteAllCookies();
        return driver;
    }

    /**
     * Inicializa Edge WebDriver
     */
    private static WebDriver initEdge(boolean headless) {
        WebDriverManager.edgedriver().browserVersion("latest").setup();
        EdgeOptions options = new EdgeOptions();
        if (headless) {
            options.addArguments("--headless=new");
        }
        options.addArguments("--start-maximized");
        WebDriver driver = new EdgeDriver(options);
        driver.manage().deleteAllCookies();
        return driver;
    }

    /**
     * Inicializa Safari WebDriver
     */
    private static WebDriver initSafari() {
        return new SafariDriver();
    }

    /**
     * Obtém instância de WebDriver (cria se não existir)
     */
    public static WebDriver getDriver() {
        WebDriver driver = driverThread.get();
        if (driver == null || isSessionInvalid(driver)) {
            driver = createDriver();
            driverThread.set(driver);
        }
        return driver;
    }

    /**
     * Verifica se a sessão do driver é válida
     */
    private static boolean isSessionInvalid(WebDriver driver) {
        try {
            return ((RemoteWebDriver) driver).getSessionId() == null;
        } catch (Exception e) {
            return true;
        }
    }

    /**
     * Encerra o driver e remove da ThreadLocal
     */
    public static void quitDriver() {
        WebDriver driver = driverThread.get();
        if (driver != null) {
            try {
                driver.quit();
                INFO("✓ WebDriver encerrado com sucesso");
            } catch (Exception e) {
                ERROR("❌ Erro ao encerrar WebDriver: " + e.getMessage());
            } finally {
                driverThread.remove();
            }
        }
    }

    /**
     * Remove driver da ThreadLocal sem encerrar
     */
    public static void removeDriver() {
        driverThread.remove();
    }

    private static void ERROR(String message) {
        Logger.ERROR(message);
    }
}
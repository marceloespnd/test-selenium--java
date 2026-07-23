package steps;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;
import pages.LoginPage;
import utils.ConfigReader;
import utils.DriverFactory;
import utils.ScreenshotUtil;

import java.text.Normalizer;

import static utils.AllureReportSetup.prepareAllureResultsFolder;
import static utils.Logger.INFO;

/**
 * Hooks para setup e teardown de testes Cucumber
 * Gerencia WebDriver e autenticação
 */
public class Hooks {

    private static volatile boolean allureStructurePrepared = false;

    /**
     * Prepara estrutura Allure antes de qualquer teste (executa uma vez)
     */
    @Before(order = 0)
    public void beforeAll() {
        if (!allureStructurePrepared) {
            synchronized (Hooks.class) {
                if (!allureStructurePrepared) {
                    INFO("📋 Preparando estrutura Allure Report...");
                    prepareAllureResultsFolder();
                    allureStructurePrepared = true;
                    INFO("✓ Estrutura Allure pronta");
                }
            }
        }
    }

    /**
     * Setup: Cria driver, acessa aplicação e faz login
     */
    @Before(order = 1)
    public void setupScenario(Scenario scenario) {
        INFO("▶️  INICIANDO CENÁRIO: " + scenario.getName());

        // Obtém driver e navega para aplicação
        WebDriver driver = DriverFactory.getDriver();
        driver.get(ConfigReader.get("base.url"));
        INFO("✓ Navegou para: " + ConfigReader.get("base.url"));

        // Realiza login automático
        String username = ConfigReader.get("username");
        String password = ConfigReader.get("password");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.fillUsername(username);
        loginPage.fillPassword(password);
        loginPage.clickLogin();

        Assertions.assertTrue(loginPage.isOnDashboard(), 
            "❌ Falha no login automático durante setup");
        INFO("✓ Login realizado com sucesso");
    }

    /**
     * Teardown: Encerra driver após cada teste
     */
    @After(order = 1)
    public void tearDown() {
        INFO("⏹️  Encerrando driver...");
        DriverFactory.quitDriver();
    }

    /**
     * Captura screenshot após cada step em caso de falha
     */
    @AfterStep
    public void afterEachStep(Scenario scenario) {
        if (scenario.isFailed()) {
            String stepName = normalizeScenarioName(scenario.getName());
            String filename = "step_failed_" + stepName;
            ScreenshotUtil.takeScreenshot(DriverFactory.getDriver(), filename);
            INFO("📸 Screenshot capturado para step falhado");
        }
    }

    /**
     * Normaliza nome do cenário para usar em nome de arquivo
     */
    private String normalizeScenarioName(String scenarioName) {
        return Normalizer.normalize(scenarioName, Normalizer.Form.NFD)
                .replaceAll("[^\\p{ASCII}]", "")
                .toLowerCase()
                .replaceAll("[^a-z0-9]", "_")
                .substring(0, Math.min(50, scenarioName.length()));
    }
}
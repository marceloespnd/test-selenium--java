package utils;

import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.ByteArrayInputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import static utils.Logger.ERROR;
import static utils.Logger.INFO;

/**
 * Utilitário para captura de screenshots
 * Salva em disco e anexa ao Allure Report
 */
public class ScreenshotUtil {

    private static final String SCREENSHOTS_DIR = "target/screenshots";
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");

    /**
     * Captura screenshot e anexa ao Allure
     */
    public static void takeScreenshot(WebDriver driver, String screenshotName) {
        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            byte[] screenshot = ts.getScreenshotAs(OutputType.BYTES);

            // Anexa ao Allure Report
            Allure.addAttachment(screenshotName, new ByteArrayInputStream(screenshot));

            // Salva em disco
            String filename = screenshotName + "_" + LocalDateTime.now().format(DATE_FORMAT) + ".png";
            Path screenshotPath = Paths.get(SCREENSHOTS_DIR, filename);
            Files.createDirectories(screenshotPath.getParent());
            Files.write(screenshotPath, screenshot);

            INFO("✓ Screenshot capturado: " + filename);

        } catch (Exception e) {
            ERROR("❌ Erro ao capturar screenshot '" + screenshotName + "': " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Captura screenshot com timestamp automático
     */
    public static String takeScreenshotWithTimestamp(WebDriver driver) {
        String filename = "screenshot_" + LocalDateTime.now().format(DATE_FORMAT);
        takeScreenshot(driver, filename);
        return filename;
    }
}
package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import static utils.Logger.ERROR;
import static utils.Logger.INFO;

public class ConfigReader {

    private static final Properties properties = new Properties();
    private static final String BASE_CONFIG = "src/test/resources/config.properties";

    static {
        try {
            // Carrega configurações base
            FileInputStream baseProps = new FileInputStream(BASE_CONFIG);
            properties.load(baseProps);
            baseProps.close();
            INFO("✓ Configurações base carregadas de: " + BASE_CONFIG);

            // Carrega configurações específicas do ambiente
            String env = properties.getProperty("env", "dev").toLowerCase();
            String envFilePath = "src/test/resources/config-" + env + ".properties";

            FileInputStream envProps = new FileInputStream(envFilePath);
            properties.load(envProps);
            envProps.close();
            INFO("✓ Configurações do ambiente [" + env.toUpperCase() + "] carregadas de: " + envFilePath);

            // Valida propriedades obrigatórias
            validateRequiredProperties();

        } catch (IOException e) {
            throw new RuntimeException("❌ ERRO CRÍTICO ao carregar configurações: " + e.getMessage(), e);
        }
    }

    /**
     * Valida se todas as propriedades obrigatórias estão presentes
     */
    private static void validateRequiredProperties() {
        String[] required = {"base.url", "browser", "implicit.wait", "explicit.wait"};
        for (String prop : required) {
            if (!properties.containsKey(prop)) {
                throw new RuntimeException("❌ Propriedade obrigatória não encontrada: " + prop);
            }
        }
        INFO("✓ Validação de propriedades obrigatórias OK");
    }

    /**
     * Obtém valor String de configuração
     */
    public static String get(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            throw new RuntimeException("❌ Chave de configuração não encontrada: " + key);
        }
        return value;
    }

    /**
     * Obtém valor String com fallback
     */
    public static String get(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }

    /**
     * Obtém valor Integer
     */
    public static int getInt(String key) {
        try {
            return Integer.parseInt(get(key));
        } catch (NumberFormatException e) {
            throw new RuntimeException("❌ Valor de configuração inválido para: " + key + " (esperado: inteiro)");
        }
    }

    /**
     * Obtém valor Boolean
     */
    public static boolean getBoolean(String key) {
        return Boolean.parseBoolean(get(key));
    }

    /**
     * Obtém valor Double
     */
    public static double getDouble(String key) {
        try {
            return Double.parseDouble(get(key));
        } catch (NumberFormatException e) {
            throw new RuntimeException("❌ Valor de configuração inválido para: " + key + " (esperado: decimal)");
        }
    }

    /**
     * Obtém tempo de espera explícita
     */
    public static int getExplicitWait() {
        return getInt("explicit.wait");
    }

    /**
     * Obtém tempo de espera implícita
     */
    public static int getImplicitWait() {
        return getInt("implicit.wait");
    }
}
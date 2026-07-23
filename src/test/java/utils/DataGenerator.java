package utils;

import java.util.UUID;
import java.util.Random;

/**
 * Gerador de dados para testes
 * Cria dados aleatórios e únicos para cenários de teste
 */
public class DataGenerator {

    private static final Random random = new Random();
    private static final String[] FIRST_NAMES = {"John", "Jane", "Michael", "Emily", "Robert", "Sarah", "James", "Anna"};
    private static final String[] LAST_NAMES = {"Smith", "Johnson", "Williams", "Brown", "Jones", "Garcia", "Miller", "Davis"};
    private static final String[] DEPARTMENTS = {"Sales", "Engineering", "HR", "Finance", "Marketing", "Operations"};

    /**
     * Gera nome de usuário único
     */
    public static String generateUsername() {
        return "user_" + UUID.randomUUID().toString().substring(0, 8).toLowerCase();
    }

    /**
     * Gera nome de usuário customizado
     */
    public static String generateUsername(String prefix) {
        return prefix.toLowerCase() + "_" + UUID.randomUUID().toString().substring(0, 6).toLowerCase();
    }

    /**
     * Gera senha segura
     * Contém: letra maiúscula, minúscula, número e caractere especial
     */
    public static String generatePassword() {
        return "Pass@" + (int) (Math.random() * 10000) + "Secure";
    }

    /**
     * Gera email único
     */
    public static String generateEmail() {
        return "test_" + UUID.randomUUID().toString().substring(0, 8) + "@example.com";
    }

    /**
     * Gera email customizado
     */
    public static String generateEmail(String prefix) {
        return prefix.toLowerCase() + "_" + System.currentTimeMillis() + "@test.com";
    }

    /**
     * Gera primeiro nome aleatório
     */
    public static String generateFirstName() {
        return FIRST_NAMES[random.nextInt(FIRST_NAMES.length)];
    }

    /**
     * Gera último nome aleatório
     */
    public static String generateLastName() {
        return LAST_NAMES[random.nextInt(LAST_NAMES.length)];
    }

    /**
     * Gera nome do meio aleatório
     */
    public static String generateMiddleName() {
        return FIRST_NAMES[random.nextInt(FIRST_NAMES.length)];
    }

    /**
     * Gera ID de funcionário único
     */
    public static String generateEmployeeId() {
        return String.format("EMP%06d", random.nextInt(1000000));
    }

    /**
     * Gera departamento aleatório
     */
    public static String generateDepartment() {
        return DEPARTMENTS[random.nextInt(DEPARTMENTS.length)];
    }

    /**
     * Gera número de telefone aleatório
     */
    public static String generatePhoneNumber() {
        return String.format("+55 (%d) 9%d-%04d",
                random.nextInt(99) + 1,
                random.nextInt(9),
                random.nextInt(10000));
    }

    /**
     * Gera ID aleatório
     */
    public static String generateId() {
        return UUID.randomUUID().toString();
    }

    /**
     * Gera número aleatório entre min e max (inclusive)
     */
    public static int generateRandomNumber(int min, int max) {
        return min + random.nextInt((max - min) + 1);
    }

    /**
     * Gera string aleatória de tamanho específico
     */
    public static String generateRandomString(int length) {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            sb.append(chars.charAt(random.nextInt(chars.length())));
        }
        return sb.toString();
    }

    /**
     * Gera nome completo
     */
    public static String generateFullName() {
        return generateFirstName() + " " + generateLastName();
    }
}

package com.example;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 * Exemples de code vulnérable pour les exercices de sécurité.
 * NE JAMAIS UTILISER CE CODE EN PRODUCTION.
 */
public class VulnerableExamples {

    // CWE-798 : Hardcoded Credentials
    private static final String API_KEY = "sk-1234567890abcdef";
    private static final String DB_PASSWORD = "admin123";

    /**
     * CWE-89 : SQL Injection
     */
    public String sqlInjectionVulnerable(String userInput) {
        String query = "SELECT * FROM users WHERE name = '" + userInput + "'";
        // DANGEREUX : Exécution de la requête
        return query;
    }

    /**
     * CWE-79 : Cross-Site Scripting (XSS)
     */
    public String xssVulnerable(String userInput) {
        // DANGEREUX : Retourner du HTML non échappé
        return "<div>" + userInput + "</div>";
    }

    /**
     * CWE-22 : Path Traversal
     */
    public String pathTraversalVulnerable(String fileName) {
        // DANGEREUX : Chemin non validé
        String path = "/var/www/uploads/" + fileName;
        return path;
    }

    /**
     * CWE-502 : Deserialization of Untrusted Data
     */
    public Object insecureDeserializationVulnerable(byte[] data) throws Exception {
        // DANGEREUX : Désérialisation de données non fiables
        java.io.ObjectInputStream ois = new java.io.ObjectInputStream(new java.io.ByteArrayInputStream(data));
        return ois.readObject();
    }

    /**
     * CWE-327 : Use of a Broken or Risky Cryptographic Algorithm
     */
    public String weakCryptoVulnerable(String data) throws Exception {
        // DANGEREUX : MD5 est un algorithme faible
        java.security.MessageDigest md = java.security.MessageDigest.getInstance("MD5");
        byte[] digest = md.digest(data.getBytes());
        return bytesToHex(digest);
    }

    /**
     * Méthode sécurisée : SQL Injection corrigée
     */
    public String sqlInjectionSafe(String userInput) {
        // SÉCURISÉ : Requête préparée
        String query = "SELECT * FROM users WHERE name = ?";
        return query;
    }

    /**
     * Méthode sécurisée : XSS corrigé
     */
    public String xssSafe(String userInput) {
        // SÉCURISÉ : Encodage HTML
        return "<div>" + escapeHtml(userInput) + "</div>";
    }

    private String escapeHtml(String input) {
        if (input == null) return "";
        return input
            .replace("&", "&amp;")
            .replace("<", "&lt;")
            .replace(">", "&gt;")
            .replace("\"", "&quot;")
            .replace("'", "&#x27;");
    }

    private String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }
}

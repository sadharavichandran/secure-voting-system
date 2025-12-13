import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.*;
import java.util.*;
import java.util.List;
import javax.crypto.*;
import javax.crypto.spec.SecretKeySpec;

public class VotingSystemMain {
    static Map<String, String[]> voters = new HashMap<>(); // id->[name,aadhaar,phone,pass,voted]
    static Map<String, Integer> results = new HashMap<>();
    static List<String> logs = new ArrayList<>();
    static final String LOG_FILE = "audit_log.txt";
    static String lastHash = "0000"; // initial chain seed

    public static void main(String[] args) {
        loadLogsAndLastHash();

        voters.put("V001", new String[]{"Test", "123456789012", "9876543210", "pass123", "no"});
        results.put("Candidate A", 0);
        results.put("Candidate B", 0);
        results.put("Candidate C", 0);
        results.put("NOTA", 0);

        new LoginWindow();
    }

    // ---------------- AES ENCRYPTION HELPERS ---------------- //
    static class CryptoUtils {
        private static final String ALGO = "AES";
        private static final byte[] keyValue = "MySuperSecretKey".getBytes(); // 16-byte key

        public static String encrypt(String data) {
            try {
                Key key = new SecretKeySpec(keyValue, ALGO);
                Cipher c = Cipher.getInstance(ALGO);
                c.init(Cipher.ENCRYPT_MODE, key);
                byte[] encVal = c.doFinal(data.getBytes(StandardCharsets.UTF_8));
                return Base64.getEncoder().encodeToString(encVal);
            } catch (Exception e) {
                return data;
            }
        }

        public static String decrypt(String encryptedData) {
            try {
                Key key = new SecretKeySpec(keyValue, ALGO);
                Cipher c = Cipher.getInstance(ALGO);
                c.init(Cipher.DECRYPT_MODE, key);
                byte[] decodedValue = Base64.getDecoder().decode(encryptedData);
                byte[] decValue = c.doFinal(decodedValue);
                return new String(decValue, StandardCharsets.UTF_8);
            } catch (Exception e) {
                return encryptedData;
            }
        }
    }

    // ---------------- LOGGING WITH FILE STORAGE & CHAINING ---------------- //
    static synchronized void addLog(String message) {
        try {
            String entry = new Date() + " - " + message;
            String combined = lastHash + entry;
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = md.digest(combined.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : hashBytes) sb.append(String.format("%02x", b));
            String newHash = sb.toString();

            String logLine = entry + " | Hash: " + newHash;

            logs.add(logLine);

            try (FileWriter fw = new FileWriter(LOG_FILE, true)) {
                fw.write(logLine + System.lineSeparator());
            }

            lastHash = newHash;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void loadLogsAndLastHash() {
        Path p = Paths.get(LOG_FILE);
        if (!Files.exists(p)) return;

        try {
            List<String> lines = Files.readAllLines(p, StandardCharsets.UTF_8);
            String prevHash = "0000";
            for (String line : lines) {
                if (line.trim().isEmpty()) continue;
                logs.add(line);
                int idx = line.lastIndexOf("| Hash:");
                if (idx >= 0) {
                    String entry = line.substring(0, idx).trim();
                    String storedHash = line.substring(idx + "| Hash:".length()).trim();

                    MessageDigest md = MessageDigest.getInstance("SHA-256");
                    byte[] computed = md.digest((prevHash + entry).getBytes(StandardCharsets.UTF_8));
                    StringBuilder sb = new StringBuilder();
                    for (byte b : computed) sb.append(String.format("%02x", b));
                    String computedHash = sb.toString();

                    if (computedHash.equals(storedHash)) {
                        prevHash = storedHash;
                    } else {
                        prevHash = storedHash;
                    }
                }
            }
            if (!logs.isEmpty()) {
                String lastLine = logs.get(logs.size() - 1);
                int idx = lastLine.lastIndexOf("| Hash:");
                if (idx >= 0) {
                    lastHash = lastLine.substring(idx + "| Hash:".length()).trim();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static boolean verifyLogIntegrity() {
        Path p = Paths.get(LOG_FILE);
        if (!Files.exists(p)) return true;

        try {
            List<String> lines = Files.readAllLines(p, StandardCharsets.UTF_8);
            String prevHash = "0000";
            int lineNo = 0;
            for (String line : lines) {
                lineNo++;
                if (line.trim().isEmpty()) continue;

                int idx = line.lastIndexOf("| Hash:");
                if (idx < 0) {
                    System.out.println("Malformed log line at: " + lineNo);
                    return false;
                }
                String entry = line.substring(0, idx).trim();
                String storedHash = line.substring(idx + "| Hash:".length()).trim();

                MessageDigest md = MessageDigest.getInstance("SHA-256");
                byte[] hashBytes = md.digest((prevHash + entry).getBytes(StandardCharsets.UTF_8));
                StringBuilder sb = new StringBuilder();
                for (byte b : hashBytes) sb.append(String.format("%02x", b));
                String computedHash = sb.toString();

                if (!storedHash.equals(computedHash)) {
                    System.out.println("Tampered entry at line " + lineNo);
                    return false;
                }
                prevHash = computedHash;
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}

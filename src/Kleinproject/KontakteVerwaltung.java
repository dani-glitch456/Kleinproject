package Kleinproject;

import java.io.*;
import java.util.ArrayList;

public class KontakteVerwaltung {

    private ArrayList<Kontakt> kontakte;
    private static final String CSV_FILE = "kontakte.csv";
    private EncryptionService encryptionService;

    public KontakteVerwaltung() {
        kontakte = new ArrayList<>();
        encryptionService = new EncryptionService();
        loadFromCSV();
    }

    public void addKontakt(Kontakt k) {
        kontakte.add(k);
        saveToCSV();
    }

    public void removeKontakt(int index) {
        if (index >= 0 && index < kontakte.size()) {
            kontakte.remove(index);
            saveToCSV();
        }
    }

    public void updateKontakt(int index, Kontakt k) {
        if (index >= 0 && index < kontakte.size()) {
            kontakte.set(index, k);
            saveToCSV();
        }
    }

    public ArrayList<Kontakt> getAlleKontakte() {
        return kontakte;
    }

    public void saveToCSV() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(CSV_FILE))) {
            for (Kontakt k : kontakte) {
                String line = k.getVorname() + "," + k.getNachname() + "," + k.getTelefonnummer() + "," + k.getEmail();
                writer.println(encryptionService.encrypt(line));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void loadFromCSV() {
        File file = new File(CSV_FILE);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String decrypted = encryptionService.decrypt(line);
                String[] parts = decrypted.split(",", -1);
                if (parts.length == 4) {
                    kontakte.add(new Kontakt(parts[0], parts[1], parts[2], parts[3]));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

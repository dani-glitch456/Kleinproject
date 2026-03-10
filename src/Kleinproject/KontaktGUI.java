package Kleinproject;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class KontaktGUI extends JFrame {

    private JTextField tfVorname;
    private JTextField tfNachname;
    private JTextField tfTelefonnummer;
    private JTextField tfEmail;
    private JButton btnHinzufügen;
    private JButton btnBearbeiten;
    private JButton btnLöschen;
    private JTable tabelle;
    private DefaultTableModel tableModel;

    private KontakteVerwaltung verwaltung;

    public KontaktGUI() {
        verwaltung = new KontakteVerwaltung();
        initUI();
        ladeKontaktliste();
        setVisible(true);
    }

    private void initUI() {
        setTitle("ContactPro - Kontaktverwaltung");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(700, 500);
        setLocationRelativeTo(null);

        // Tabelle
        String[] spalten = {"Vorname", "Nachname", "Telefonnummer", "E-Mail"};
        tableModel = new DefaultTableModel(spalten, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };
        tabelle = new JTable(tableModel);
        tabelle.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Eingabefelder
        tfVorname = new JTextField();
        tfNachname = new JTextField();
        tfTelefonnummer = new JTextField();
        tfEmail = new JTextField();

        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Kontakt-Details"));
        inputPanel.add(new JLabel("Vorname:"));
        inputPanel.add(tfVorname);
        inputPanel.add(new JLabel("Nachname:"));
        inputPanel.add(tfNachname);
        inputPanel.add(new JLabel("Telefonnummer:"));
        inputPanel.add(tfTelefonnummer);
        inputPanel.add(new JLabel("E-Mail:"));
        inputPanel.add(tfEmail);

        // Buttons
        btnHinzufügen = new JButton("Hinzufügen");
        btnBearbeiten = new JButton("Bearbeiten");
        btnLöschen = new JButton("Löschen");

        JPanel btnPanel = new JPanel(new FlowLayout());
        btnPanel.add(btnHinzufügen);
        btnPanel.add(btnBearbeiten);
        btnPanel.add(btnLöschen);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(inputPanel, BorderLayout.CENTER);
        bottomPanel.add(btnPanel, BorderLayout.SOUTH);

        setLayout(new BorderLayout(10, 10));
        add(new JScrollPane(tabelle), BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        // Event-Handler
        btnHinzufügen.addActionListener(e -> kontaktHinzufügen());
        btnBearbeiten.addActionListener(e -> kontaktBearbeiten());
        btnLöschen.addActionListener(e -> kontaktLöschen());

        tabelle.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int row = tabelle.getSelectedRow();
                if (row >= 0) {
                    Kontakt k = verwaltung.getAlleKontakte().get(row);
                    tfVorname.setText(k.getVorname());
                    tfNachname.setText(k.getNachname());
                    tfTelefonnummer.setText(k.getTelefonnummer());
                    tfEmail.setText(k.getEmail());
                }
            }
        });
    }

    private void ladeKontaktliste() {
        tableModel.setRowCount(0);
        for (Kontakt k : verwaltung.getAlleKontakte()) {
            tableModel.addRow(new Object[]{k.getVorname(), k.getNachname(), k.getTelefonnummer(), k.getEmail()});
        }
    }

    private void kontaktHinzufügen() {
        String vorname = tfVorname.getText().trim();
        String nachname = tfNachname.getText().trim();
        String telefon = tfTelefonnummer.getText().trim();
        String email = tfEmail.getText().trim();

        if (vorname.isEmpty() || nachname.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Vorname und Nachname dürfen nicht leer sein!",
                    "Eingabefehler", JOptionPane.ERROR_MESSAGE);
            return;
        }

        verwaltung.addKontakt(new Kontakt(vorname, nachname, telefon, email));
        ladeKontaktliste();
        clearFields();
    }

    private void kontaktBearbeiten() {
        int row = tabelle.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this,
                    "Bitte einen Kontakt auswählen!",
                    "Kein Kontakt ausgewählt", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String vorname = tfVorname.getText().trim();
        String nachname = tfNachname.getText().trim();
        String telefon = tfTelefonnummer.getText().trim();
        String email = tfEmail.getText().trim();

        if (vorname.isEmpty() || nachname.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Vorname und Nachname dürfen nicht leer sein!",
                    "Eingabefehler", JOptionPane.ERROR_MESSAGE);
            return;
        }

        verwaltung.updateKontakt(row, new Kontakt(vorname, nachname, telefon, email));
        ladeKontaktliste();
        clearFields();
    }

    private void kontaktLöschen() {
        int row = tabelle.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this,
                    "Bitte einen Kontakt auswählen!",
                    "Kein Kontakt ausgewählt", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Kontakt wirklich löschen?",
                "Bestätigen", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            verwaltung.removeKontakt(row);
            ladeKontaktliste();
            clearFields();
        }
    }

    private void clearFields() {
        tfVorname.setText("");
        tfNachname.setText("");
        tfTelefonnummer.setText("");
        tfEmail.setText("");
        tabelle.clearSelection();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(KontaktGUI::new);
    }
}

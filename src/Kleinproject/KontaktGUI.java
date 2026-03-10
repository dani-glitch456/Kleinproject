package Kleinproject;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class KontaktGUI extends JFrame {
    private JPanel panel1;
    private JLabel vorname;
    private JTextField tfvorname;
    private JLabel nachname;
    private JTextField tfnachname;
    private JLabel telefonnummer;
    private JTextField tftelefonnummer;
    private JLabel email;
    private JTextField tfemail;
    private JButton btnHinzufügen;
    private JButton btnÄndern;
    private JButton btnLöschen;

    private JTable table;
    private DefaultTableModel tableModel;

    private KontakteVerwaltung verwaltung = new KontakteVerwaltung();

    public KontaktGUI() {


        setContentPane(panel1);
        setSize(600, 400);
        setTitle("Konto");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        String[] columNames = {"Vorname", "Nachname", "Telefon", "E-Mail"};
        tableModel = new DefaultTableModel(columNames, 0);
        table = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(550, 150));

        panel1.add(scrollPane);

        // BUTTON HINZUFÜGEN
        btnHinzufügen.addActionListener(e -> {

            String v = tfvorname.getText();
            String n = tfnachname.getText();
            String t = tftelefonnummer.getText();
            String em = tfemail.getText();

            Kontakt k = new Kontakt(v, n, t, em);

            verwaltung.addKontakt(k);

            tableModel.addRow(new Object[]{
                    k.getVorname(),
                    k.getNachname(),
                    k.getTelefonnummer(),
                    k.getEmail()
            });

            tfvorname.setText("");
            tfnachname.setText("");
            tftelefonnummer.setText("");
            tfemail.setText("");

        });

        // BUTTON LÖSCHEN
        btnLöschen.addActionListener(e -> {

            int row = table.getSelectedRow();

            if (row != -1) {

                verwaltung.removeKontakt(row);
                tableModel.removeRow(row);

            }

        });

        // BUTTON ÄNDERN
        btnÄndern.addActionListener(e -> {

            int row = table.getSelectedRow();

            if (row != -1) {

                String v = tfvorname.getText();
                String n = tfnachname.getText();
                String t = tftelefonnummer.getText();
                String em = tfemail.getText();

                Kontakt k = new Kontakt(v, n, t, em);

                verwaltung.updateKontakt(row, k);

                tableModel.setValueAt(v, row, 0);
                tableModel.setValueAt(n, row, 1);
                tableModel.setValueAt(t, row, 2);
                tableModel.setValueAt(em, row, 3);

            }

        });

        // Wenn man eine Zeile anklickt → Textfelder füllen
        table.getSelectionModel().addListSelectionListener(e -> {

            int row = table.getSelectedRow();

            if (row != -1) {

                tfvorname.setText(tableModel.getValueAt(row, 0).toString());
                tfnachname.setText(tableModel.getValueAt(row, 1).toString());
                tftelefonnummer.setText(tableModel.getValueAt(row, 2).toString());
                tfemail.setText(tableModel.getValueAt(row, 3).toString());

            }

        });

        setVisible(true);
    }


    public static void main(String[] args) {

        new KontaktGUI();

    }

}


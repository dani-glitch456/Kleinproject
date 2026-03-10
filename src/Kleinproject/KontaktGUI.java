package Kleinproject;

import javax.swing.*;

public class KontaktGUI extends JFrame{
    private JPanel panel1;
    private JLabel vorname;
    private JTextField textField1;
    private JLabel nachname;
    private JTextField textField2;
    private JLabel telefonnummer;
    private JTextField textField3;
    private JLabel email;
    private JTextField textField4;
    private JButton btnHinzufügen;
    private JButton btnÄndern;
    private JButton btnLöschen;

private Kontakt kontakt;

    public KontaktGUI(){

        kontakt = new Kontakt("Daniel", "Jehle", "+43 676 570 3620", "danieljehle83@gmail.com");
        setContentPane(panel1);
        setSize(600, 400);
        setTitle("Konto");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        String[] columNames = {"Vorname", "Nachname", "Telefon", "E-Mail"};
        setVisible(true);


    }
    public static void main(String[] args) {

        new KontaktGUI();

    }
}



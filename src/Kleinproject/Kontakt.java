package Kleinproject;



public class Kontakt {
    String vorname;
    String nachname;
    String telefonnummer;
    String email;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefonnummer() {
        return telefonnummer;
    }

    public void setTelefonnummer(String telefonnummer) {
        this.telefonnummer = telefonnummer;
    }

    public String getNachname() {
        return nachname;
    }

    public void setNachname(String nachname) {
        this.nachname = nachname;
    }

    public String getVorname() {
        return vorname;
    }

    public void setVorname(String vorname) {
        this.vorname = vorname;
    }

    public Kontakt(String vorname, String nachname, String telefonnummer, String email) {
        this.vorname = vorname;
        this.nachname= nachname;
        this.telefonnummer= telefonnummer;
        this.email= email;
    }
}

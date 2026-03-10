package Kleinproject;



import java.util.ArrayList;

public class KontakteVerwaltung {

    private ArrayList<Kontakt> kontakte = new ArrayList<>();

    public void addKontakt(Kontakt k) {
        kontakte.add(k);
    }

    public void removeKontakt(int index) {
        if (index >= 0 && index < kontakte.size()) {
            kontakte.remove(index);
        }
    }

    public void updateKontakt(int index, Kontakt k) {
        if (index >= 0 && index < kontakte.size()) {
            kontakte.set(index, k);
        }
    }

    public ArrayList<Kontakt> getAlleKontakte() {
        return kontakte;
    }
}
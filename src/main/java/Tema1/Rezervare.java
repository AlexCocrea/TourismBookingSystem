package Tema1;

public class Rezervare implements Entity<Integer>{
    private int id;
    private String numeClient;
    private String telefon;
    private int nrBilete;
    private Excursie excursie;

    public Rezervare(int id, String numeClient, String telefon, int nrBilete, Excursie excursie) {
        this.id = id;
        this.numeClient = numeClient;
        this.telefon = telefon;
        this.nrBilete = nrBilete;
        this.excursie = excursie;
    }

    public  Integer getId() {
        return id;
    }

    public String getNumeClient() {
        return numeClient;
    }

    public String getTelefon() {
        return telefon;
    }

    public int getNrBilete() {
        return nrBilete;
    }

    public Excursie getExcursie() {
        return excursie;
    }
}

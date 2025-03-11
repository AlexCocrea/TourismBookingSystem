package Tema1;

import java.time.LocalTime;

public class Excursie implements Entity<Integer> {
    private int id;
    private String obiectiv;
    private String firmaTransport;
    private LocalTime oraPlecare;
    private double pret;
    private int locuriDisponibile;

    public Excursie(int id, String obiectiv, String firmaTransport, LocalTime oraPlecare, double pret, int locuriDisponibile) {
        this.id = id;
        this.obiectiv = obiectiv;
        this.firmaTransport = firmaTransport;
        this.oraPlecare = oraPlecare;
        this.pret = pret;
        this.locuriDisponibile = locuriDisponibile;
    }

    public Integer getId() {
        return id;
    }

    public String getObiectiv() {
        return obiectiv;
    }

    public String getFirmaTransport() {
        return firmaTransport;
    }

    public LocalTime getOraPlecare() {
        return oraPlecare;
    }

    public double getPret() {
        return pret;
    }

    public int getLocuriDisponibile() {
        return locuriDisponibile;
    }

    public void rezervaLocuri(int nrLocuri) {
        if (nrLocuri <= locuriDisponibile) {
            locuriDisponibile -= nrLocuri;
        } else {
            throw new IllegalArgumentException("Locuri insuficiente.");
        }
    }
}


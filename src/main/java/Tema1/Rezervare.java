package Tema1;

import jakarta.persistence.*;

@Entity
@Table(name = "Rezervari")
public class Rezervare implements BEntity<Integer> {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "numeClient")
    private String numeClient;

    private String telefon;

    @Column(name = "nrBilete")
    private int nrBilete;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "excursieId")
    private Excursie excursie;

    public Rezervare() {}

    public Rezervare(int id, String numeClient, String telefon, int nrBilete, Excursie excursie) {
        this.id = id;
        this.numeClient = numeClient;
        this.telefon = telefon;
        this.nrBilete = nrBilete;
        this.excursie = excursie;
    }

    public Integer getId() {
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

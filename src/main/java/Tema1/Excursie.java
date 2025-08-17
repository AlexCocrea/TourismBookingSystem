package Tema1;

import jakarta.persistence.*;
import java.time.LocalTime;
import java.util.List;

@Entity
@Table(name = "Excursii")
public class Excursie implements BEntity<Integer> {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String obiectiv;

    @Column(name = "firmaTransport")
    private String firmaTransport;

    @Column(name = "oraPlecare")
    @Convert(converter = LocalTimeAttributeConverter.class)
    private LocalTime oraPlecare;

    private double pret;

    @Column(name = "locuriDisponibile")
    private int locuriDisponibile;

    @OneToMany(mappedBy = "excursie", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<Rezervare> rezervari;

    public Excursie() {}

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

    public List<Rezervare> getRezervari() {
        return rezervari;
    }

    public void rezervaLocuri(int nrLocuri) {
        if (nrLocuri <= locuriDisponibile) {
            locuriDisponibile -= nrLocuri;
        } else {
            throw new IllegalArgumentException("Locuri insuficiente.");
        }
    }

    @Override
    public String toString() {
        return "Excursie{" +
                "id=" + id +
                ", firmaTransport='" + firmaTransport + '\'' +
                ", locuriDisponibile=" + locuriDisponibile +
                ", obiectiv='" + obiectiv + '\'' +
                ", oraPlecare=" + oraPlecare +
                ", pret=" + pret +
                '}';
    }

}

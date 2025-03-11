package Tema1;

import java.util.List;

public interface RezervareRepository extends Repository<Integer, Rezervare> {
    void saveRezervare(Rezervare rezervare);
    List<Rezervare> getRezervari();
}

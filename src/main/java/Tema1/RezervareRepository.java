package Tema1;

import java.util.List;

public interface RezervareRepository {
    void saveRezervare(Rezervare rezervare);
    List<Rezervare> getRezervari();
}

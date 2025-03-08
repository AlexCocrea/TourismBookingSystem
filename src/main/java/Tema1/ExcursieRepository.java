package Tema1;

import java.util.List;

public interface ExcursieRepository {
    List<Excursie> loadExcursii();
    void saveExcursie(Excursie excursie);
    void updateExcursie(Excursie excursie);
}


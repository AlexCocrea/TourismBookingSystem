package Tema1;

import java.util.List;

public interface ExcursieRepository extends Repository<Integer, Excursie>{
    List<Excursie> showExcursii();
    void saveExcursie(Excursie excursie);
    void updateExcursie(Excursie excursie);
}


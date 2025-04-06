package Tema1;

import java.util.List;

public interface IExcursieRepository extends Repository<Integer, Excursie>{


    void updateLocuriDisponibile(Excursie excursie);

    void adaugaRezervare(Integer excursieId, String numeClient, String telefon, int nrBilete);

    Excursie findById(int excursieId);
}


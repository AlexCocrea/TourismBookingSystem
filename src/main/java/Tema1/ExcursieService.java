package Tema1;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

public class ExcursieService {
    private IExcursieRepository excursieRepository;

    public ExcursieService(IExcursieRepository excursieRepository) {
        this.excursieRepository = excursieRepository;
    }

    public List<Excursie> getAllExcursii() {
        return (List<Excursie>) excursieRepository.findAll();
    }

    public void rezervaLocuri(int excursieId, String numeClient, String telefon, int nrBilete) {
        Excursie excursie = excursieRepository.findById(excursieId);
        if (excursie != null) {
            if (excursie.getLocuriDisponibile() >= nrBilete) {
                excursie.rezervaLocuri(nrBilete);
                excursieRepository.updateLocuriDisponibile(excursie);
                excursieRepository.adaugaRezervare(excursieId, numeClient, telefon, nrBilete);
            } else {
                throw new IllegalArgumentException("Nu sunt suficiente locuri disponibile!");
            }
        }
    }

    public List<Excursie> searchExcursii(String obiectiv, LocalTime startTime, LocalTime endTime) {
        Iterable<Excursie> allExcursiiIterable = excursieRepository.findAll();
        List<Excursie> allExcursii = StreamSupport.stream(allExcursiiIterable.spliterator(), false)
                .collect(Collectors.toList());
        List<Excursie> result = new ArrayList<>();

        for (Excursie excursie : allExcursii) {
            if (excursie.getObiectiv().equalsIgnoreCase(obiectiv)) {
                if (!excursie.getOraPlecare().isBefore(startTime) && !excursie.getOraPlecare().isAfter(endTime)) {
                    result.add(excursie);
                }
            }
        }

        return result;
    }

}

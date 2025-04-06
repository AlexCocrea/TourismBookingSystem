package Tema1;

import java.util.List;
import java.util.Optional;

public class RezervareService {
    private IRezervareRepository rezervareRepository;
    private IExcursieRepository excursieRepository;

    public RezervareService(IRezervareRepository rezervareRepository, IExcursieRepository excursieRepository) {
        this.rezervareRepository = rezervareRepository;
        this.excursieRepository = excursieRepository;
    }

    public Optional<Rezervare> saveRezervare(Rezervare rezervare) {
        Optional<Excursie> excursieOpt = excursieRepository.findOne(rezervare.getExcursie().getId());
        if (excursieOpt.isPresent()) {
            Excursie excursie = excursieOpt.get();
            if (excursie.getLocuriDisponibile() >= rezervare.getNrBilete()) {
                excursie.rezervaLocuri(rezervare.getNrBilete());
                excursieRepository.update(excursie);
                return rezervareRepository.save(rezervare);
            } else {
                throw new IllegalArgumentException("Nu sunt suficiente locuri disponibile.");
            }
        }
        return Optional.empty();
    }

    public List<Rezervare> getAllRezervari() {
        return (List<Rezervare>) rezervareRepository.findAll();
    }

    public Optional<Rezervare> findRezervareById(int id) {
        return rezervareRepository.findOne(id);
    }

    public Optional<Rezervare> updateRezervare(Rezervare rezervare) {
        return rezervareRepository.update(rezervare);
    }

    public Optional<Rezervare> deleteRezervare(int id) {
        return rezervareRepository.delete(id);
    }
}

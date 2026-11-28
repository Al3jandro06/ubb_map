package service;

import domain.Inchiriere;
import domain.Masina;
import repository.IRepository;
import repository.RepositoryException;

import java.util.Date;
import java.util.List;

public class InchiriereService {
    private final IRepository<Inchiriere> repository;
    private final MasinaService masinaService;

    public InchiriereService(IRepository<Inchiriere> repository, MasinaService masinaService) {
        this.repository = repository;
        this.masinaService = masinaService;
    }

    public void addInchiriere(int id, int masinaId, Date inceput, Date sfarsit) throws ServiceException, RepositoryException {
        if (inceput == null || sfarsit == null || inceput.after(sfarsit)) {
            throw new ServiceException("Perioada inchirierii este invalida!");
        }

        Masina masina = masinaService.getMasina(masinaId);

        if (masina == null) {
            throw new ServiceException("Masina de inchiriat nu exista!");
        }

        for (Inchiriere inchiriere : repository.getAll()) {
            if (inchiriere.getMasina().getId() == masinaId) {
                if(!(inceput.after(inchiriere.getDataSfarsit()) || sfarsit.before(inchiriere.getDataInceput()))) {
                    throw new ServiceException("Masina este deja inchiriata in aceasta perioada!");
                }
            }
        }

        repository.add(new Inchiriere(id, masina, inceput, sfarsit));
    }

    public List<Inchiriere> getAllInchirieri() {
        return this.repository.getAll();
    }

    public boolean existaInchirieriPentruMasina(int masinaId) {
        for(Inchiriere inchiriere : repository.getAll()) {
            if (inchiriere.getMasina().getId() == masinaId) {
                return true;
            }
        }
        return false;
    }
}

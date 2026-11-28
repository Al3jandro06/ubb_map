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

    private void valideazaPerioada(Date inceput, Date sfarsit) throws ServiceException {
        if (inceput == null || sfarsit == null || inceput.after(sfarsit)) {
            throw new ServiceException("Perioada inchirierii este invalida!");
        }
    }

    private void verificaSuprapunere(int masinaId, Date inceput, Date sfarsit, Integer idExclus) throws ServiceException {
        for (Inchiriere inchiriere : repository.getAll()) {
            if (inchiriere.getMasina().getId() == masinaId
                    && (idExclus == null || inchiriere.getId() != idExclus)
                    && !(inceput.after(inchiriere.getDataSfarsit()) || sfarsit.before(inchiriere.getDataInceput()))) {
                throw new ServiceException("Masina este deja inchiriata in aceasta perioada!");
            }
        }
    }

    public void addInchiriere(int id, int masinaId, Date inceput, Date sfarsit) throws ServiceException, RepositoryException {
        valideazaPerioada(inceput, sfarsit);
        Masina masina = masinaService.getMasina(masinaId);
        verificaSuprapunere(masinaId, inceput, sfarsit, null);
        repository.add(new Inchiriere(id, masina, inceput, sfarsit));
    }

    public Inchiriere getInchiriere(int id) throws ServiceException {
        Inchiriere inchiriere = this.repository.findById(id);
        if (inchiriere == null) {
            throw new ServiceException("Inchirierea cautata nu exista!");
        }
        return inchiriere;
    }

    public void updateInchiriere(int id, int masinaId, Date inceput, Date sfarsit) throws ServiceException, RepositoryException {
        getInchiriere(id);
        valideazaPerioada(inceput, sfarsit);
        Masina masina = masinaService.getMasina(masinaId);
        verificaSuprapunere(masinaId, inceput, sfarsit, id);
        repository.update(new Inchiriere(id, masina, inceput, sfarsit));
    }

    public void deleteInchiriere(int id) throws RepositoryException {
        repository.delete(id);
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

package service;

import domain.Masina;
import repository.IRepository;
import repository.RepositoryException;

import java.util.List;

public class MasinaService {
    private final IRepository<Masina> repository;

    public MasinaService(IRepository<Masina> repository) {
        this.repository = repository;
    }

    public void addMasina(int id, String marca, String model) throws ServiceException, RepositoryException {
        if (marca == null || marca.isBlank() || model == null || model.isBlank()) {
            throw new ServiceException("Marca si modelul nu pot fi goale!");
        }
        this.repository.add(new Masina(id, marca, model));
    }

    public Masina getMasina(int id) throws ServiceException {
        Masina masina = this.repository.findById(id);
        if(masina == null) {
            throw new ServiceException("Masina cautata nu exista!");
        }
        return masina;
    }

    public List<Masina> getAllMasini() {
        return this.repository.getAll();
    }

    public void updateMasina(int id, String marca, String model) throws ServiceException, RepositoryException {
        if (marca == null || marca.isBlank() || model == null || model.isBlank()) {
            throw new ServiceException("Marca si modelul nu pot fi goale!");
        }
        this.repository.update(new Masina(id, marca, model));
    }

    public void deleteMasina(int id) throws RepositoryException {
        this.repository.delete(id);
    }
}

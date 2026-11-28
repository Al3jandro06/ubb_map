package repository;

import domain.Entity;

import java.util.ArrayList;
import java.util.List;

public class MemoryRepository<T extends Entity> implements IRepository<T> {
    private final List<T> entities = new ArrayList<>();


    @Override
    public void add(T entity) throws RepositoryException {
        if(findById(entity.getId()) != null) {
            throw new RepositoryException("Element duplicat id=" + entity.getId());
        }
        this.entities.add(entity);
    }

    @Override
    public T findById(int id) {
        for (T entity : this.entities) {
            if(entity.getId() == id)
                return entity;
        }
        return null;
    }

    @Override
    public List<T> getAll() {
        return new ArrayList<>(this.entities);
    }

    @Override
    public void update(T entity) throws RepositoryException {
        for (int i = 0; i < entities.size(); i++) {
            if (entities.get(i).getId() == entity.getId()) {
                entities.set(i, entity);
                return;
            }
        }
        throw new RepositoryException("Elementul nu exista!");
    }

    @Override
    public void delete(int id) throws RepositoryException {
        T elemToDelete = findById(id);
        if (elemToDelete == null) {
            throw new RepositoryException("Elementul nu exista!");
        }
        this.entities.remove(elemToDelete);
    }
}

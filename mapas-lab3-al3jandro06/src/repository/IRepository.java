package repository;

import domain.Entity;

import java.util.List;

public interface IRepository<T extends Entity> {
    void add(T entity) throws RepositoryException;
    T findById(int id);
    List<T> getAll();
    void update(T entity) throws RepositoryException;
    void delete(int id) throws RepositoryException;
}

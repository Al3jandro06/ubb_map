package repository;

import domain.Entity;

public abstract class AbstractFileRepository<T extends Entity> extends MemoryRepository<T> {
    protected String fileName;

    public AbstractFileRepository(String fileName) {
        this.fileName = fileName;
    }

    @Override
    public void add(T entity) throws RepositoryException {
        super.add(entity);
        writeFile();
    }

    @Override
    public void update(T entity) throws RepositoryException {
        super.update(entity);
        writeFile();
    }

    @Override
    public void delete(int id) throws RepositoryException {
        super.delete(id);
        writeFile();
    }

    protected abstract void readFile() throws RepositoryException;

    protected abstract void writeFile() throws RepositoryException;
}

package repository;

import domain.Entity;

import java.io.*;
import java.util.ArrayList;

public class BinaryFileRepository<T extends Entity> extends AbstractFileRepository<T> {
    public BinaryFileRepository(String fileName) {
        super(fileName);
        try {
            readFile();
        } catch (RepositoryException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected void readFile() throws RepositoryException {
        try {
            try (FileInputStream fis = new FileInputStream(fileName);
                 ObjectInputStream ois = new ObjectInputStream(fis)) {
                this.entities = (ArrayList<T>) ois.readObject();
            }
        } catch(FileNotFoundException e) {
            //System.out.println("Pornim cu un repository nou");
        } catch(IOException | ClassNotFoundException e) {
            throw new RepositoryException("Eroare la citirea fisierului " + fileName, e);
        }
    }

    @Override
    protected void writeFile() throws RepositoryException {
        try {
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
                oos.writeObject(this.entities);
            }
        } catch (IOException e) {
            throw new RepositoryException("Eroare la scrierea fisierului " + fileName, e);
        }
    }
}

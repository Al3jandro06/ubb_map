package repository;

import util.EntityConverter;
import domain.Entity;

import java.io.*;

public class TextFileRepository<T extends Entity> extends AbstractFileRepository<T> {
    protected EntityConverter<T> converter;

    public TextFileRepository(String fileName, EntityConverter<T> converter) {
        super(fileName);
        this.converter = converter;
        try {
            readFile();
        } catch (RepositoryException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected void readFile() throws RepositoryException {
        File file = new File(this.fileName);

        if (file.isDirectory()) {
            throw new RepositoryException("Calea indicata este un director!");
        }

        try {
            try (var reader = new BufferedReader(new FileReader(this.fileName))) {
                String line = reader.readLine();
                while (line != null) {
                    this.entities.add(converter.stringToObject(line));
                    line = reader.readLine();
                }
            }
        } catch (FileNotFoundException e) {
            //System.out.println("Pornim cu un repository nou");
        } catch (IOException e) {
            throw new RepositoryException("Eroare la citirea fisierului " + fileName, e);
        }
    }

    @Override
    protected void writeFile() throws RepositoryException {
        try {
            try (var writer = new BufferedWriter(new FileWriter(this.fileName))) {
                for (T entitiy : entities) {
                    writer.write(converter.objectToString(entitiy));
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            throw new RepositoryException("Eroare la scrierea fisierului " + fileName, e);
        }
    }
}

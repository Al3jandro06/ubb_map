import domain.Inchiriere;
import domain.Masina;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import repository.BinaryFileRepository;
import repository.MemoryRepository;
import repository.RepositoryException;
import repository.TextFileRepository;
import util.InchiriereConverter;
import util.MasinaConverter;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

public class RepositoryTest {
    @TempDir Path temp;

    @Test
    void memoryCrud() throws Exception {
        MemoryRepository<Masina> r = new MemoryRepository<>();
        assertNull(r.findById(1));
        assertTrue(r.getAll().isEmpty());
        r.add(new Masina(1,"BMW","X5"));
        assertThrows(RepositoryException.class, () -> r.add(new Masina(1,"Audi","A4")));
        assertEquals("BMW",r.findById(1).getMarca());
        r.getAll().clear();
        assertEquals(1,r.getAll().size()); // copie defensiva a listei
        assertThrows(RepositoryException.class, () -> r.update(new Masina(99,"A","B")));
        r.update(new Masina(1,"Audi","A4"));
        assertEquals("Audi",r.findById(1).getMarca());
        assertThrows(RepositoryException.class, () -> r.delete(99));
        r.delete(1);
        assertNull(r.findById(1));
        assertEquals("Elementul nu exista!",new RepositoryException("Elementul nu exista!").getMessage());
        Throwable cauza = new Exception("cauza");
        assertSame(cauza,new RepositoryException("eroare",cauza).getCause());
    }

    @Test
    void convertoriSiValidari() throws Exception {
        MasinaConverter mc = new MasinaConverter();
        Masina m = new Masina(1,"BMW","X5");
        assertEquals("1,BMW,X5",mc.objectToString(m));
        assertEquals(m,mc.stringToObject("1,BMW,X5"));
        assertThrows(IllegalArgumentException.class, () -> mc.stringToObject("1,BMW"));
        assertThrows(NumberFormatException.class, () -> mc.stringToObject("abc,BMW,X5"));
        MemoryRepository<Masina> masini = new MemoryRepository<>();
        masini.add(m);
        InchiriereConverter ic = new InchiriereConverter(masini);
        Inchiriere i = new Inchiriere(2,m,new Date(1000),new Date(2000));
        assertEquals("2,1,1000,2000",ic.objectToString(i));
        assertEquals(i,ic.stringToObject("2,1,1000,2000"));
        assertThrows(IllegalArgumentException.class, () -> ic.stringToObject("2,1,1000"));
        assertThrows(IllegalArgumentException.class, () -> ic.stringToObject("2,99,1000,2000"));
        assertThrows(NumberFormatException.class, () -> ic.stringToObject("2,1,abc,2000"));
    }

    @Test
    void textPersistenceCrud() throws Exception {
        Path f = temp.resolve("masini.txt");
        TextFileRepository<Masina> r = new TextFileRepository<>(f.toString(),new MasinaConverter());
        assertTrue(r.getAll().isEmpty());
        r.add(new Masina(1,"BMW","X5"));
        r.add(new Masina(2,"Audi","A4"));
        assertEquals(2,new TextFileRepository<>(f.toString(),new MasinaConverter()).getAll().size());
        assertThrows(RepositoryException.class, () -> r.add(new Masina(1,"X","Y")));
        r.update(new Masina(1,"Ford","Focus"));
        assertEquals("Ford",new TextFileRepository<>(f.toString(),new MasinaConverter()).findById(1).getMarca());
        r.delete(2);
        assertEquals(1,new TextFileRepository<>(f.toString(),new MasinaConverter()).getAll().size());
        assertThrows(RepositoryException.class, () -> r.delete(99));
        assertThrows(RepositoryException.class, () -> r.update(new Masina(99,"X","Y")));
    }

    @Test
    void textInchirieriPersistence() throws Exception {
        MemoryRepository<Masina> masini = new MemoryRepository<>();
        Masina m = new Masina(1,"BMW","X5");
        masini.add(m);
        Path f = temp.resolve("inchirieri.txt");
        InchiriereConverter converter = new InchiriereConverter(masini);
        TextFileRepository<Inchiriere> r = new TextFileRepository<>(f.toString(),converter);
        r.add(new Inchiriere(1,m,new Date(1000),new Date(2000)));
        assertEquals(1,new TextFileRepository<>(f.toString(),converter).findById(1).getMasina().getId());
        assertThrows(IllegalArgumentException.class, () -> new TextFileRepository<>(f.toString(),new InchiriereConverter(new MemoryRepository<>())));
    }

    @Test
    void binaryPersistenceCrud() throws Exception {
        Path f = temp.resolve("masini.data");
        BinaryFileRepository<Masina> r = new BinaryFileRepository<>(f.toString());
        assertTrue(r.getAll().isEmpty());
        r.add(new Masina(1,"BMW","X5"));
        r.add(new Masina(2,"Audi","A4"));
        assertEquals(2,new BinaryFileRepository<Masina>(f.toString()).getAll().size());
        r.update(new Masina(1,"Ford","Focus"));
        assertEquals("Ford",new BinaryFileRepository<Masina>(f.toString()).findById(1).getMarca());
        r.delete(2);
        assertEquals(1,new BinaryFileRepository<Masina>(f.toString()).getAll().size());
        assertThrows(RepositoryException.class, () -> r.add(new Masina(1,"X","Y")));
        assertThrows(RepositoryException.class, () -> r.delete(99));
        assertThrows(RepositoryException.class, () -> r.update(new Masina(99,"X","Y")));
    }

    @Test
    void eroriCitireSiScriere() throws Exception {
        Path invalid = temp.resolve("nu_exista").resolve("fisier.txt");
        TextFileRepository<Masina> text = new TextFileRepository<>(invalid.toString(),new MasinaConverter());
        assertThrows(RepositoryException.class, () -> text.add(new Masina(1,"A","B")));
        BinaryFileRepository<Masina> binary = new BinaryFileRepository<>(temp.resolve("nu_exista").resolve("fisier.data").toString());
        assertThrows(RepositoryException.class, () -> binary.add(new Masina(1,"A","B")));
        Path textCorupt = temp.resolve("corupt.txt");
        Files.writeString(textCorupt,"invalid");
        assertThrows(IllegalArgumentException.class, () -> new TextFileRepository<>(textCorupt.toString(),new MasinaConverter()));
        Path binaryCorupt = temp.resolve("corupt.data");
        Files.writeString(binaryCorupt,"invalid");
        assertThrows(RuntimeException.class, () -> new BinaryFileRepository<Masina>(binaryCorupt.toString()));
        Path director = Files.createDirectory(temp.resolve("director"));
        assertThrows(RuntimeException.class, () -> new TextFileRepository<>(director.toString(),new MasinaConverter()));
    }
}

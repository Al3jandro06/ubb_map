import org.junit.jupiter.api.Test;
import repository.MemoryRepository;
import repository.RepositoryException;
import service.InchiriereService;
import service.MasinaService;
import service.ServiceException;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

public class ServiceTest {
    private Date d(long day) { return new Date(day * 86400000L); }

    @Test
    void masinaCrudSiValidari() throws Exception {
        MasinaService s = new MasinaService(new MemoryRepository<>());
        assertTrue(s.getAllMasini().isEmpty());
        assertThrows(ServiceException.class, () -> s.getMasina(1));
        assertThrows(ServiceException.class, () -> s.addMasina(1, null, "X"));
        assertThrows(ServiceException.class, () -> s.addMasina(1, " ", "X"));
        assertThrows(ServiceException.class, () -> s.addMasina(1, "BMW", null));
        assertThrows(ServiceException.class, () -> s.addMasina(1, "BMW", " "));
        s.addMasina(1, "BMW", "X5");
        assertEquals("BMW", s.getMasina(1).getMarca());
        assertEquals(1, s.getAllMasini().size());
        assertThrows(RepositoryException.class, () -> s.addMasina(1, "Audi", "A4"));
        assertThrows(ServiceException.class, () -> s.updateMasina(1, "", "X"));
        assertThrows(ServiceException.class, () -> s.updateMasina(1, "BMW", ""));
        assertThrows(RepositoryException.class, () -> s.updateMasina(99, "Audi", "A4"));
        s.updateMasina(1, "Audi", "A4");
        assertEquals("A4", s.getMasina(1).getModel());
        s.deleteMasina(1);
        assertThrows(RepositoryException.class, () -> s.deleteMasina(1));
    }

    @Test void inchiriereCrudPerioadeSiSuprapuneri() throws Exception {
        MasinaService masini = new MasinaService(new MemoryRepository<>());
        masini.addMasina(1, "BMW", "X5");
        masini.addMasina(2, "Audi", "A4");
        InchiriereService s = new InchiriereService(new MemoryRepository<>(), masini);
        assertTrue(s.getAllInchirieri().isEmpty());
        assertThrows(ServiceException.class, () -> s.getInchiriere(42));
        assertThrows(ServiceException.class, () -> s.addInchiriere(1, 1, null, d(3)));
        assertThrows(ServiceException.class, () -> s.addInchiriere(1, 1, d(1), null));
        assertThrows(ServiceException.class, () -> s.addInchiriere(1, 1, d(4), d(3)));
        assertThrows(ServiceException.class, () -> s.addInchiriere(1, 99, d(1), d(3)));
        s.addInchiriere(1, 1, d(10), d(15));
        assertEquals(1, s.getAllInchirieri().size());
        assertTrue(s.existaInchirieriPentruMasina(1));
        assertFalse(s.existaInchirieriPentruMasina(2));
        assertEquals(1, s.getInchiriere(1).getMasina().getId());
        assertThrows(RepositoryException.class, () -> s.addInchiriere(1, 2, d(10), d(15)));
        assertThrows(ServiceException.class, () -> s.addInchiriere(2, 1, d(12), d(20)));
        assertThrows(ServiceException.class, () -> s.addInchiriere(2, 1, d(5), d(10)));
        s.addInchiriere(2, 1, d(16), d(20));
        s.addInchiriere(3, 1, d(1), d(9));
        s.addInchiriere(4, 2, d(10), d(15));
        assertThrows(ServiceException.class, () -> s.updateInchiriere(99, 1, d(1), d(2)));
        assertThrows(ServiceException.class, () -> s.updateInchiriere(1, 1, d(20), d(10)));
        assertThrows(ServiceException.class, () -> s.updateInchiriere(1, 99, d(10), d(15)));
        assertThrows(ServiceException.class, () -> s.updateInchiriere(1, 1, d(17), d(19)));
        s.updateInchiriere(1, 1, d(10), d(15)); // nu se suprapune cu ea insasi
        s.updateInchiriere(1, 2, d(20), d(25));
        assertEquals(2, s.getInchiriere(1).getMasina().getId());
        s.deleteInchiriere(1);
        assertThrows(RepositoryException.class, () -> s.deleteInchiriere(1));
        assertFalse(s.existaInchirieriPentruMasina(99));
    }

    @Test void exceptiiAuMesajSiCauza() {
        Throwable cauza = new IllegalArgumentException("x");
        assertSame(cauza, new ServiceException("eroare", cauza).getCause());
        assertEquals("eroare", new ServiceException("eroare").getMessage());
    }

}

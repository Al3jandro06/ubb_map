import domain.Inchiriere;
import domain.Masina;
import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

public class DomainTest {
    @Test
    void masinaMethods() {
        Masina a = new Masina(1,"BMW","X5"), b = new Masina(2,"BMW","X5");
        Masina c = new Masina(3,"Audi","A4");
        assertEquals(1,a.getId());
        assertEquals("BMW",a.getMarca());
        assertEquals("X5",a.getModel());
        assertEquals(a,b);
        assertEquals(a.hashCode(),b.hashCode());
        assertNotEquals(a,c);
        assertNotEquals(a,null);
        assertNotEquals(a,"BMW");
        assertTrue(a.toString().contains("BMW"));
        a.setMarca("Audi");
        a.setModel("A4");
        assertEquals("Audi",a.getMarca());
        assertEquals("A4",a.getModel());
    }

    @Test
    void inchiriereMethods() {
        Masina m = new Masina(1, "BMW", "X5");
        Date a = new Date(1000), b = new Date(2000);
        Inchiriere x = new Inchiriere(1, m, a, b), y = new Inchiriere(2, m, a, b);
        a.setTime(9000);
        b.setTime(9000);
        assertEquals(1000, x.getDataInceput().getTime());
        assertEquals(2000, x.getDataSfarsit().getTime());
        assertEquals(1, x.getId());
        assertEquals(m, x.getMasina());
        assertEquals(x, y);
        assertEquals(x.hashCode(), y.hashCode());
        assertNotEquals(x, null);
        assertNotEquals(x, m);
        assertNotEquals(x, new Inchiriere(3, m, new Date(3000), new Date(4000)));
        assertTrue(x.toString().contains("Inchiriere"));
    }
}

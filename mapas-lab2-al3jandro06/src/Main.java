import domain.Inchiriere;
import domain.Masina;
import repository.IRepository;
import repository.MemoryRepository;
import repository.RepositoryException;
import service.InchiriereService;
import service.MasinaService;
import service.ServiceException;
import ui.ConsoleUI;

import java.text.ParseException;
import java.text.SimpleDateFormat;

public class Main {
    static void main(String[] args) throws ParseException, ServiceException, RepositoryException {
        IRepository<Masina> masinaRepository = new MemoryRepository<>();
        IRepository<Inchiriere> inchiriereRepository = new MemoryRepository<>();
        MasinaService masinaService = new MasinaService(masinaRepository);
        InchiriereService inchiriereService = new InchiriereService(inchiriereRepository, masinaService);

        masinaService.addMasina(1, "BMW", "X5");
        masinaService.addMasina(2, "Audi", "A4");
        masinaService.addMasina(3, "Dacia", "Logan");
        masinaService.addMasina(4, "Mercedes", "C-Class");
        masinaService.addMasina(5, "Volkswagen", "Golf");

        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        format.setLenient(false);

        inchiriereService.addInchiriere(1, 1, format.parse("2026-11-01"), format.parse("2026-11-05"));
        inchiriereService.addInchiriere(2, 2, format.parse("2026-11-03"), format.parse("2026-11-08"));
        inchiriereService.addInchiriere(3, 3, format.parse("2026-11-10"), format.parse("2026-11-15"));
        inchiriereService.addInchiriere(4, 1, format.parse("2026-11-10"), format.parse("2026-11-12"));
        inchiriereService.addInchiriere(5, 5, format.parse("2026-11-20"), format.parse("2026-11-25"));

        ConsoleUI ui = new ConsoleUI(masinaService, inchiriereService);
        ui.run();
    }
}

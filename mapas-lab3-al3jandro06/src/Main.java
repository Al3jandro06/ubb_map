import util.InchiriereConverter;
import util.MasinaConverter;
import domain.Inchiriere;
import domain.Masina;
import repository.*;
import service.InchiriereService;
import service.MasinaService;
import service.ServiceException;
import ui.ConsoleUI;
import util.Settings;

import java.text.ParseException;
import java.text.SimpleDateFormat;

public class Main {
    static void main(String[] args) throws ServiceException, RepositoryException, ParseException {
        IRepository<Masina> masinaRepository;
        IRepository<Inchiriere> inchiriereRepository;
        Settings settings = Settings.getInstance();

        switch (settings.getRepositoryType()) {
            case "memory":
                masinaRepository = new MemoryRepository<>();
                inchiriereRepository = new MemoryRepository<>();
                break;
            case "binary":
                masinaRepository = new BinaryFileRepository<>(settings.getMasiniFile());
                inchiriereRepository = new BinaryFileRepository<>(settings.getInchirieriFile());
                break;
            case "text":
                masinaRepository = new TextFileRepository<>(settings.getMasiniFile(), new MasinaConverter());
                inchiriereRepository = new TextFileRepository<>(settings.getInchirieriFile(), new InchiriereConverter(masinaRepository));
                break;
            default:
                throw new IllegalArgumentException("Tip repository necunoscut: " + settings.getRepositoryType());
        }

        MasinaService masinaService = new MasinaService(masinaRepository);
        InchiriereService inchiriereService = new InchiriereService(inchiriereRepository, masinaService);

//        masinaService.addMasina(1, "BMW", "X5");
//        masinaService.addMasina(2, "Audi", "A4");
//        masinaService.addMasina(3, "Dacia", "Logan");
//        masinaService.addMasina(4, "Mercedes", "C-Class");
//        masinaService.addMasina(5, "Volkswagen", "Golf");
//
//        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
//        format.setLenient(false);
//
//        inchiriereService.addInchiriere(1, 1, format.parse("2026-11-01"), format.parse("2026-11-05"));
//        inchiriereService.addInchiriere(2, 2, format.parse("2026-11-03"), format.parse("2026-11-08"));
//        inchiriereService.addInchiriere(3, 3, format.parse("2026-11-10"), format.parse("2026-11-15"));
//        inchiriereService.addInchiriere(4, 1, format.parse("2026-11-10"), format.parse("2026-11-12"));
//        inchiriereService.addInchiriere(5, 5, format.parse("2026-11-20"), format.parse("2026-11-25"));

        ConsoleUI ui = new ConsoleUI(masinaService, inchiriereService);
        ui.run();
    }
}

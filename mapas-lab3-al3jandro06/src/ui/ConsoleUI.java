package ui;

import domain.Inchiriere;
import domain.Masina;
import repository.RepositoryException;
import service.InchiriereService;
import service.MasinaService;
import service.ServiceException;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class ConsoleUI {
    private final MasinaService masinaService;
    private final InchiriereService inchiriereService;
    private final Scanner scanner = new Scanner(System.in);

    public ConsoleUI(MasinaService masinaService, InchiriereService inchiriereService) {
        this.masinaService = masinaService;
        this.inchiriereService = inchiriereService;
    }

    private int readInt(String mesaj) {
        System.out.println(mesaj);
        return Integer.parseInt(scanner.nextLine().trim());
    }

    private String readString(String mesaj) {
        System.out.println(mesaj);
        return scanner.nextLine();
    }

    private Date readDate(String mesaj) {
        System.out.println(mesaj);
        String input = scanner.nextLine();

        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");

        format.setLenient(false);

        try {
            return format.parse(input);
        } catch (ParseException e) {
            throw new IllegalArgumentException("Data invalida! Folositi formatul yyyy-MM-dd.");
        }
    }

    private void meniu() {
        System.out.println("\n=== MENIU ===");
        System.out.println("1. Adauga masina");
        System.out.println("2. Afiseaza masini");
        System.out.println("3. Cauta masina");
        System.out.println("4. Modifica masina");
        System.out.println("5. Sterge masina");
        System.out.println("6. Adauga inchiriere");
        System.out.println("7. Afiseaza inchirieri");
        System.out.println("8. Cauta inchiriere");
        System.out.println("9. Modifica inchiriere");
        System.out.println("10. Sterge inchiriere");
        System.out.println("0. Iesire");
    }

    public void run() {
        while(true) {
            meniu();

            try {
                int optiune = readInt("Introduceti optiunea: ");

                switch (optiune) {
                    case 1:
                        addMasina();
                        break;
                    case 2:
                        afiseazaMasini();
                        break;
                    case 3:
                        cautareMasina();
                        break;
                    case 4:
                        modificaMasina();
                        break;
                    case 5:
                        stergeMasina();
                        break;
                    case 6:
                        addInchiriere();
                        break;
                    case 7:
                        afiseazaInchirieri();
                        break;
                    case 8:
                        cautareInchiriere();
                        break;
                    case 9:
                        modificaInchiriere();
                        break;
                    case 10:
                        stergeInchiriere();
                        break;
                    case 0:
                        System.out.println("La revedere!");
                        return;
                    default:
                        System.out.println("Optiune invalida!");
                }
            } catch (RepositoryException | ServiceException | IllegalArgumentException e) {
                System.out.println("Eroare: " + e.getMessage());
            }
        }
    }

    private void addMasina() throws ServiceException, RepositoryException {
        int id = readInt("ID: ");
        String marca = readString("Marca: ");
        String model = readString("Model: ");
        masinaService.addMasina(id, marca, model);
        System.out.println("Masina adaugata!");
    }

    private void afiseazaMasini() {
        for (Masina m : masinaService.getAllMasini()) {
            System.out.println(m);
        }
    }

    private void cautareMasina() throws ServiceException {
        int id = readInt("ID: ");
        System.out.println(masinaService.getMasina(id));
    }

    private void modificaMasina() throws ServiceException, RepositoryException {
        int id = readInt("ID: ");
        String marca = readString("Marca noua: ");
        String model = readString("Model nou: ");
        masinaService.updateMasina(id, marca, model);
        System.out.println("Masina modificata!");
    }

    private void stergeMasina() throws RepositoryException {
        int id = readInt("ID: ");
        if (inchiriereService.existaInchirieriPentruMasina(id)) {
            throw new IllegalArgumentException("Masina are inchirieri si nu poate fi stearsa!");
        }
        masinaService.deleteMasina(id);
        System.out.println("Masina stearsa!");
    }

    private void addInchiriere() throws ServiceException, RepositoryException {
        int id = readInt("ID inchiriere: ");
        int masinaId = readInt("ID masina: ");
        Date inceput = readDate("Data inceput (yyyy-MM-dd): ");
        Date sfarsit = readDate("Data sfarsit (yyyy-MM-dd): ");
        inchiriereService.addInchiriere(id, masinaId, inceput, sfarsit);
        System.out.println("Inchiriere adaugata!");
    }

    private void afiseazaInchirieri() {
        for (Inchiriere i : inchiriereService.getAllInchirieri()) {
            System.out.println(i);
        }
    }

    private void cautareInchiriere() throws ServiceException {
        int id = readInt("ID inchiriere: ");
        System.out.println(inchiriereService.getInchiriere(id));
    }

    private void modificaInchiriere() throws ServiceException, RepositoryException {
        int id = readInt("ID inchiriere: ");
        int masinaId = readInt("ID masina nou: ");
        Date inceput = readDate("Data inceput noua (yyyy-MM-dd): ");
        Date sfarsit = readDate("Data sfarsit noua (yyyy-MM-dd): ");
        inchiriereService.updateInchiriere(id, masinaId, inceput, sfarsit);
        System.out.println("Inchiriere modificata!");
    }

    private void stergeInchiriere() throws RepositoryException {
        int id = readInt("ID inchiriere: ");
        inchiriereService.deleteInchiriere(id);
        System.out.println("Inchiriere stearsa!");
    }
}

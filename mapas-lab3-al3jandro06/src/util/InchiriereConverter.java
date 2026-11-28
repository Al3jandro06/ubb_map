package util;

import domain.Inchiriere;
import domain.Masina;
import repository.IRepository;

import java.util.Date;

public class InchiriereConverter implements EntityConverter<Inchiriere> {
    private final IRepository<Masina> masini;

    public InchiriereConverter(IRepository<Masina> masini) {
        this.masini = masini;
    }

    @Override
    public String objectToString(Inchiriere inchiriere) {
        return inchiriere.getId() + "," + inchiriere.getMasina().getId() + ","
                + inchiriere.getDataInceput().getTime() + "," + inchiriere.getDataSfarsit().getTime();
    }

    @Override
    public Inchiriere stringToObject(String line) {
        String[] tokens = line.split(",");
        if (tokens.length != 4) {
            throw new IllegalArgumentException("Format inchiriere invalid!");
        }
        int id = Integer.parseInt(tokens[0]);
        int masinaId = Integer.parseInt(tokens[1]);
        Masina masina = masini.findById(masinaId);
        if (masina == null) {
            throw new IllegalArgumentException("Masina inexistenta: " + masinaId);
        }
        long inceput = Long.parseLong(tokens[2]);
        long sfarsit = Long.parseLong(tokens[3]);
        return new Inchiriere(id, masina, new Date(inceput), new Date(sfarsit));
    }
}

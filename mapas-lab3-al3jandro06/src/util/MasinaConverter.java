package util;

import domain.Masina;

public class MasinaConverter implements EntityConverter<Masina> {

    @Override
    public String objectToString(Masina masina) {
        return masina.getId() + "," + masina.getMarca() + "," + masina.getModel();
    }

    @Override
    public Masina stringToObject(String line) {
        String[] tokens = line.split(",");
        if(tokens.length != 3) {
            throw new IllegalArgumentException("Format masina invalid!");
        }
        int id = Integer.parseInt(tokens[0]);
        String marca = tokens[1];
        String model = tokens[2];
        return new Masina(id, marca, model);
    }
}

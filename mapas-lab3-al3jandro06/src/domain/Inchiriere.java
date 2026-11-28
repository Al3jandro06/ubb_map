package domain;

import java.util.Date;
import java.util.Objects;

public class Inchiriere extends Entity {
    private Masina masina;
    private Date dataInceput;
    private Date dataSfarsit;


    public Inchiriere(int id, Masina masina, Date dataInceput, Date dataSfarsit) {
        super(id);
        this.masina = masina;
        this.dataInceput = new Date(dataInceput.getTime());
        this.dataSfarsit = new Date(dataSfarsit.getTime());
    }

    public Masina getMasina() {
        return masina;
    }

    public Date getDataInceput() {
        return dataInceput;
    }

    public Date getDataSfarsit() {
        return dataSfarsit;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Inchiriere that = (Inchiriere) o;
        return Objects.equals(masina, that.masina) && Objects.equals(dataInceput, that.dataInceput) && Objects.equals(dataSfarsit, that.dataSfarsit);
    }

    @Override
    public int hashCode() {
        return Objects.hash(masina, dataInceput, dataSfarsit);
    }

    @Override
    public String toString() {
        return "Inchiriere{" +
                "id=" + id +
                ", masina=" + masina +
                ", dataInceput=" + dataInceput +
                ", dataSfarsit=" + dataSfarsit +
                '}';
    }
}

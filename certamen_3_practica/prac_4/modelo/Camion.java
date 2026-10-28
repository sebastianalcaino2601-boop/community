package modelo;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Camion extends Vehiculo {
    private int capacidadToneladas;

    public Camion(String patente, String marca, int tarifaDiaria, LocalDate fechaUltimaRevision, int capacidadToneladas) {
        super(patente, marca, tarifaDiaria, fechaUltimaRevision);
        this.capacidadToneladas = capacidadToneladas;
    }

    @Override
    public int calculaCosto(LocalDate inicio, LocalDate termino) {
        int dias = (int) ChronoUnit.DAYS.between(inicio, termino);
        return dias > 7 ? (int) (dias*0.9) : dias;
    }

    @Override
    public int getEdadMinima() {
        return 25;
    }

    @Override
    public String toString() {
        return super.toString()+";"+capacidadToneladas;
    }
}

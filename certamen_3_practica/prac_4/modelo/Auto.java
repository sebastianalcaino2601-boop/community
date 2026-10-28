package modelo;

import java.time.DayOfWeek;
import java.time.LocalDate;

public class Auto extends Vehiculo{
    private int pasajeros;

    public Auto(String patente, String marca, int tarifaDiaria, LocalDate fechaUltimaRevision, int pasajeros) {
        super(patente, marca, tarifaDiaria, fechaUltimaRevision);
        this.pasajeros = pasajeros;
    }

    @Override
    public int calculaCosto(LocalDate inicio, LocalDate termino) {
        double costoReal = 0;
        LocalDate actual = inicio;

        while(!actual.isAfter(termino)) {
            DayOfWeek dia = actual.getDayOfWeek();

            if(dia == DayOfWeek.SATURDAY || dia == DayOfWeek.SUNDAY) {
                costoReal += getTarifaDiaria()*1.15;
            } else {
                costoReal += getTarifaDiaria();
            }
            actual.plusDays(1);
        }
        return (int) costoReal;
    }

    @Override
    public int getEdadMinima() {
        return 21;
    }

    @Override
    public String toString() {
        return super.toString()+";"+pasajeros;
    }
}

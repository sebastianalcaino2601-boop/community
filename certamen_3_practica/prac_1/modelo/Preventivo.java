package modelo;
import excepciones.MantenimientoException;

import java.time.LocalDate;

public class Preventivo extends Mantenimiento {
    private boolean incluyeRepuestos;

    public Preventivo(String codigo, LocalDate fecha, int costoHora, int horas, Tecnico tecnicoAsignado, boolean incluyeRepuestos) throws MantenimientoException {
        super(codigo, fecha, costoHora, horas, tecnicoAsignado);
        this.incluyeRepuestos = incluyeRepuestos;
    }

    @Override
    public double calcularCostoTotal() {
        return (incluyeRepuestos) ? getCostoHora()*getHoras()*1.1 : getCostoHora()*getHoras();
    }

    @Override
    public String toString() {
        return "PREVENTIVO;" + getCodigo() + ";" + getFecha().format(getDtf()) + ";" + getCostoHora() + ";" + getHoras() + ";" + getTecnicoAsignado().getRut()
                + ";" + incluyeRepuestos;
    }
}

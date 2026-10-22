package modelo;
import excepciones.MantenimientoException;

import java.time.LocalDate;

public class Correctivo extends Mantenimiento{
    private int costoRespuestos;

    public Correctivo(String codigo,LocalDate fecha, int costoHora, int horas, Tecnico tecnicoAsignado, int costoRespuestos) throws MantenimientoException {
        super(codigo, fecha, costoHora, horas, tecnicoAsignado);
        if(costoRespuestos < 0) {throw new MantenimientoException("El costo de los repuestos no puede ser menor a 0.");}
        this.costoRespuestos = costoRespuestos;
    }

    @Override
    public double calcularCostoTotal() {
        return getCostoHora()*getHoras() + costoRespuestos;
    }

    @Override
    public String toString() {
        return "CORRECTIVO" + getCodigo() + ";" + getFecha().format(getDtf()) + ";" + getCostoHora() + ";" + getHoras() + ";"+ getTecnicoAsignado().getRut()
                + ";" + costoRespuestos;
    }
}

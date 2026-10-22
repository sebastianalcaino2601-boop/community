package modelo;
import excepciones.MantenimientoException;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public abstract class Mantenimiento {
    private String codigo;
    private LocalDate fecha;
    private int costoHora;
    private int horas;
    private Tecnico tecnicoAsignado;
    private DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public Mantenimiento(String codigo, LocalDate fecha, int costoHora, int horas, Tecnico tecnicoAsignado) throws MantenimientoException {
        if(codigo == null) {throw new MantenimientoException("El código debe ser válido.");}
        if(fecha == null) {throw new MantenimientoException("La fecha debe ser válida.");}
        if(costoHora <= 0 || horas <= 0) {throw new MantenimientoException("El valor no debe ser menor o igual a 0.");}
        if(tecnicoAsignado == null) {throw new MantenimientoException("Debe haber un técnico asignado.");}
        this.codigo = codigo;
        this.fecha = fecha;
        this.costoHora = costoHora;
        this.horas = horas;
        this.tecnicoAsignado = tecnicoAsignado;
    }

    public String getCodigo() {return codigo;}
    public LocalDate getFecha() {return fecha;}
    public int getCostoHora() {return costoHora;}
    public int getHoras() {return horas;}
    public Tecnico getTecnicoAsignado() {return tecnicoAsignado;}
    public DateTimeFormatter getDtf() {return dtf;}

    public abstract double calcularCostoTotal();
}

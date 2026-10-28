package modelo;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.time.Period;

public class Arriendo {
    private Vehiculo vehiculo;
    private Cliente cliente;
    private LocalDate fechaInicio;
    private LocalDate fechaTermino;

    public Arriendo(Vehiculo v, Cliente c, LocalDate inicio, LocalDate termino) {
        this.vehiculo = v;
        this.cliente = c;
        this.fechaInicio = inicio;
        this.fechaTermino = termino;
    }

    public Vehiculo getVehiculo() {return vehiculo;}
    public LocalDate getFechaInicio() {return fechaInicio;}
    public LocalDate getFechaTermino() {return fechaTermino;}

    public long getDias() {
        return ChronoUnit.DAYS.between(fechaInicio, fechaTermino);
    }

    public Period getDuracion() {
        return Period.between(fechaInicio, fechaTermino);
    }

    public int getCosto() {
        return this.vehiculo.calculaCosto(fechaInicio, fechaTermino);
    }

    public boolean isVigente(LocalDate fecha) {
        return !this.fechaInicio.isAfter(fecha) && !this.fechaTermino.isBefore(fecha);
    }

    public boolean seSolapaCon(LocalDate fechaInicio, LocalDate fechaTermino) {
        return !this.fechaInicio.isAfter(fechaTermino) && !this.fechaInicio.isBefore(fechaInicio);
    }

    @Override
    public String toString() {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        return vehiculo.getPatente()+";"+cliente.getRut()+";"+fechaInicio.format(dtf)+";"+fechaTermino.format(dtf);
    }
}

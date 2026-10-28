package modelo;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.Period;
import java.util.Optional;

public class Cliente {
    private String rut;
    private String nombre;
    private LocalDate fechaNacimiento;
    private LocalDate fechaVencLicencia;
    private ArrayList<Arriendo> arriendos;

    public Cliente(String rut, String nombre, LocalDate fechaNacimiento, LocalDate fechaVencLicencia) {
        this.rut = rut;
        this.nombre = nombre;
        this.fechaNacimiento = fechaNacimiento;
        this.fechaVencLicencia = fechaVencLicencia;
        this.arriendos = new ArrayList<>();
    }

    public String getRut() {return rut;}
    public LocalDate getFechaNacimiento() {return fechaNacimiento;}
    public String getNombre() {return nombre;}
    public LocalDate getFechaVencLicencia() {return fechaVencLicencia;}
    public ArrayList<Arriendo> getArriendos() {return arriendos;}
    public void setFechaVencLicencia(LocalDate fechaVencLicencia) {this.fechaVencLicencia = fechaVencLicencia;}

    public int getEdad() {
        return Period.between(fechaNacimiento, LocalDate.now()).getYears();
    }
    public void addArriendo(Arriendo a) {
        if(a!=null && !arriendos.contains(a)) arriendos.add(a);
    }

    public Optional<Arriendo> buscaArriendoVigente(LocalDate fecha) {
        for(Arriendo a : arriendos) {
            if(a.isVigente(fecha)) return Optional.of(a);
        }
        return Optional.empty();
    }

    @Override
    public String toString() {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        return rut+";"+nombre+";"+fechaVencLicencia.format(dtf);
    }
}


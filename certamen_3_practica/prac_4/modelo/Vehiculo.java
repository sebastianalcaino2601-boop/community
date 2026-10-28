package modelo;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.time.LocalDate;

public abstract class Vehiculo implements Arrendable{
    private String patente;
    private String marca;
    private int tarifaDiaria;
    private LocalDate fechaUltimaRevision;
    private ArrayList<Arriendo> arriendos;

    public Vehiculo(String patente, String marca, int tarifaDiaria, LocalDate fechaUltimaRevision) {
        this.patente = patente;
        this.marca = marca;
        this.tarifaDiaria = tarifaDiaria;
        this.fechaUltimaRevision = fechaUltimaRevision;
        this.arriendos = new ArrayList<>();
    }

    public String getPatente() {return patente;}
    public String getMarca() {return marca;}
    public int getTarifaDiaria() {return tarifaDiaria;}

    public void addArriendo(Arriendo a) {
        if(a!=null && !arriendos.contains(a)) arriendos.add(a);
    }

    public boolean isDisponible(LocalDate inicio, LocalDate termino) {
        for(Arriendo a : arriendos) {
            if(a.seSolapaCon(inicio, termino)) return false;
        }
        return true;
    }

    public boolean isRevisionVigente(LocalDate fecha) {
        return ChronoUnit.MONTHS.between(fechaUltimaRevision, fecha) < 12;
    }

    @Override
    public String toString() {
       return patente+";"+marca+";"+tarifaDiaria;
    }
}

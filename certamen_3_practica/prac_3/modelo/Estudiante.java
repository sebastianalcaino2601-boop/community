package modelo;
import java.util.ArrayList;
import java.util.Optional;
public class Estudiante {
    private String rut;
    private String nombre;
    private ArrayList<Taller> talleres;

    public Estudiante(String rut, String nombre) {
        this.rut = rut;
        this.nombre = nombre;
        this.talleres = new ArrayList<>();
    }

    public String getRut() {return rut;}
    public String getNombre() {return nombre;}
    public ArrayList<Taller> getTalleres() {return talleres;}
    public void setNombre(String nombre) {this.nombre = nombre;}

    public void addTaller(Taller l) {
        if(l != null && !talleres.contains(l)) {
            talleres.add(l);
            l.addEstudiante(this);
        }
    }

    public void removeTaller(Taller l) {
        if(l != null && talleres.contains(l)) {
            talleres.remove(l);
            l.removeEstudiante(this);
        }
    }

    public Optional<Taller> buscaTaller(String codigo) {
        for(Taller l : talleres) {
            if(l.getCodigo().equals(codigo)) return Optional.of(l);
        }
        return Optional.empty();
    }

    @Override
    public String toString() {
        return rut + ";" + nombre;
    }
}

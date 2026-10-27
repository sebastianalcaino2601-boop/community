package modelo;
import java.util.ArrayList;
import java.util.Optional;

public class Taller {
    private String codigo;
    private String nombre;
    private int cupos;
    private Categoria categoria;
    private ArrayList<Estudiante> inscritos;
    private ArrayList<Estudiante> listaEspera;

    public Taller(String codigo, String nombre, int cupos, Categoria categoria) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.cupos = cupos;
        this.categoria = categoria;
        this.inscritos = new ArrayList<>();
        this.listaEspera = new ArrayList<>();
    }

    public String getCodigo() {return codigo;}
    public String getNombre() {return nombre;}
    public int getCupos() {return cupos;}
    public Categoria getCategoria() {return categoria;}
    public ArrayList<Estudiante> getInscritos() {return inscritos;}
    public ArrayList<Estudiante> getListaEspera() {return listaEspera;}

    public void addEstudiante(Estudiante e) {
        if (e != null && !inscritos.contains(e)) {
            inscritos.add(e);
            if (!e.getTalleres().contains(this)) {
                e.addTaller(this);
            }
        }
    }

    public void removeEstudiante(Estudiante e) {
        if(e != null && inscritos.contains(e)) {
            inscritos.remove(e);
            e.removeTaller(this);
        }
    }

    public Optional<Estudiante> buscaEstudiante(String rut) {
        for(Estudiante e : inscritos) {
            if(e.getRut().equals(rut)) return Optional.of(e);
        }
        return Optional.empty();
    }

    public boolean hayCupo() {
        return inscritos.size() < cupos;
    }

    public void addEnEspera(Estudiante e) {
        if(e!=null) listaEspera.addLast(e);
    }

    public boolean estaEnEspera(String rut) {
        if(rut != null) {
            for(Estudiante e : listaEspera) {
                if(e.getRut().equals(rut)) {
                    return true;
                }
            }
        }
        return false;
    }

    public Optional<Estudiante> siguienteEnEspera() {
        if(!listaEspera.isEmpty()) {
            Estudiante e = listaEspera.removeFirst();
            return Optional.of(e);
        }
        return Optional.empty();
    }

    @Override
    public String toString() {
        return codigo+";"+nombre+";"+categoria+";"+cupos;
    }
}

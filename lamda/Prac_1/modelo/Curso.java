package modelo;

import java.io.Serializable;
import java.util.ArrayList;

public class Curso implements Serializable {
    private String codigo;
    private String nombre;
    private Area area;
    private int cupos;
    private ArrayList<String> inscritos;

    public Curso(String codigo, String nombre, Area area, int cupos) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.area = area;
        this.cupos = cupos;
        this.inscritos = new ArrayList<>();
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public Area getArea() {
        return area;
    }

    public int getCupos() {
        return cupos;
    }

    public int getCuposLibres() {
        return this.cupos - inscritos.size();
    }
    public boolean isInscrito(String alumno) {
        return inscritos.contains(alumno);
    }

    public void inscribe(String alumno) {
        if(!inscritos.contains(alumno)) inscritos.add(alumno);
    }

    @Override
    public String toString() {
        return nombre+" (libres: "+getCuposLibres()+")";
    }
}
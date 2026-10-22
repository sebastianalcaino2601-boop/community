package modelo;

import excepciones.MantenimientoException;

public class Tecnico {
    private String rut;
    private String nombre;
    private EstadoTecnico tecnico;

    public Tecnico(String rut, String nombre, EstadoTecnico tecnico) throws MantenimientoException {
        if(rut == null || nombre == null) {
            throw new MantenimientoException("El rut o el nombre no pueden ser nulos.");
        }
        this.rut = rut;
        this.nombre = nombre;
        this.tecnico = tecnico;
    }

    public String getRut() {return rut;}
    public String getNombre() {return nombre;}
    public EstadoTecnico getEstado() {return tecnico;}

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public void setEstado(EstadoTecnico tecnico) {
        this.tecnico = tecnico;
    }

    @Override
    public String toString() {
        return "TECNICO" + ";"+ rut + ";" + nombre + ";" + getEstado();
    }
}

package modelo;

import excepciones.MantenimientoException;

public class Tecnico {
    private String rut;
    private String nombre;
    private EstadoTecnico tecnico;

    public Tecnico(String rut, String nombre, EstadoTecnico estado) throws MantenimientoException {
        if(rut == null || nombre == null) {
            throw new MantenimientoException("El rut o el nombre no pueden ser nulos.");
        }
        this.rut = rut;
        this.nombre = nombre;
        this.tecnico = estado;
    }

    public String getRut() {return rut;}
    public String nombre() {return nombre;}
    public EstadoTecnico tecnico() {return tecnico;}

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public void setTecnico(EstadoTecnico tecnico) {
        this.tecnico = tecnico;
    }

    @Override
    public String toString() {
        return rut + ";" + nombre + ";" + tecnico;
    }
}

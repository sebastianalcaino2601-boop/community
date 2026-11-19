package Modelo;

public class Empleado {
    private String rut;
    private String nombre;
    private TipoEmpleado tipo;
    private String departamento;

    public Empleado(String rut, String nombre, TipoEmpleado tipo, String departamento) {
        this.rut = rut;
        this.nombre = nombre;
        this.tipo = tipo;
        this.departamento = departamento;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public TipoEmpleado getTipo() {
        return tipo;
    }

    public void setTipo(TipoEmpleado tipo) {
        this.tipo = tipo;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    @Override
    public String toString() {
        return "Empleado{" +
                "rut='" + rut + '\'' +
                ", nombre='" + nombre + '\'' +
                ", tipo=" + tipo +
                ", departamento='" + departamento + '\'' +
                '}';
    }
}

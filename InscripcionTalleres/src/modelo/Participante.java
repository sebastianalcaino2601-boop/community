package modelo;

public class Participante {
    private String rut;
    private String nombre;
    private String correo;

    public Participante(String rut, String nombre, String correo) {
        this.rut = rut;
        this.nombre = nombre;
        this.correo = correo;
    }
    public String getRut() {
        return rut;
    }

    public String toString() {
        return rut+";"+nombre+";"+correo;
    }
}

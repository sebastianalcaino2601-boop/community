package modelo;
import java.time.LocalDate;
import java.util.ArrayList;
import excepciones.*;

public class Taller {
    private String codigo;
    private String nombre;
    private LocalDate fecha;
    private int cupos;
    private ArrayList<Participante> participantes;

    public Taller(String codigo, String nombre, LocalDate fecha, int cupos) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.fecha = fecha;
        this.cupos = cupos;
        this.participantes = new ArrayList<>();
    }

    public void agregar(Participante p) throws TallerException{
        for(Participante p1 : participantes ){
            if(p1.getRut().equals(p.getRut())){
                throw new  TallerException("Ya existe en el taller");
            }
        }
        participantes.add(p);
    }

    public boolean quitar(String rut) throws TallerException{
        for(Participante p : participantes ){
            if(p.getRut().equals(rut)){
                System.out.println(rut + " fue eliminado del taller");
                return participantes.remove(p);
            }
        }
        throw new TallerException(rut+" no existe en el taller");
    }

    public boolean hayCupo(){
        return cupos >= participantes.size();
    }

    public String getCodigo() {
        return codigo;
    }

    public String toString(){
        return codigo+";"+nombre+";"+fecha+";"+cupos;
    }

}

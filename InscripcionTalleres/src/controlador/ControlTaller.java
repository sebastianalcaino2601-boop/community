package controlador;
import modelo.*;
import excepciones.*;
import persistencia.*;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.time.LocalDate;
import java.io.*;

public class ControlTaller {
    private static ControlTaller instancia;
    private ArrayList<Taller> tallers;
    private PersistenciaTaller persistencia;
    private ControlTaller(){
        persistencia = new  PersistenciaTaller();
        try{
            tallers = persistencia.cargar();
        }catch(IOException e){
            tallers = new ArrayList<>();
        }
    }

    public static ControlTaller getInstancia(){
        if(instancia == null){
            instancia = new ControlTaller();
        }
        return instancia;
    }

    public void crearTaller(String codigo, String nombre, LocalDate fecha, int cupos) throws TallerException, FileNotFoundException {
        for(Taller t : tallers){
            if(t.getCodigo().equals(codigo)){
                throw new TallerException("El taller ya existe");
            }else if(cupos <= 0){
                throw new TallerException("El taller no tiene cupos");
            }

            Taller nuevo = new Taller(codigo,nombre,fecha,cupos);
            tallers.add(nuevo);
            persistencia.guardar(tallers);
        }
    }

    public void inscribir(String codigo, String rut, String nombre, String correo) throws TallerException, FileNotFoundException {
        for(Taller t : tallers){
            if(!t.getCodigo().equals(codigo)){
                throw new TallerException("ERROR: El taller no existe");
            }
            if(!t.hayCupo()){
                throw new TallerException("ERROR: El taller no tiene cupo");
            }
            Participante p =  new Participante(rut,nombre,correo);
            t.agregar(p);
            persistencia.guardar(tallers);
        }
    }

    public String[] listarTalleres() {
        String[] resultado = new String[tallers.size()];

        for (int i = 0; i < tallers.size(); i++) {
            resultado[i] = tallers.get(i).toString();
        }

        return resultado;
    }

}

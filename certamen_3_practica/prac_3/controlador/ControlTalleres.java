package controlador;
import modelo.*;
import excepciones.TallerException;
import java.util.Optional;
import java.util.ArrayList;

public class ControlTalleres {
    private static ControlTalleres instance = new ControlTalleres();
    public static ControlTalleres getInstance() {return instance;}
    private ArrayList<Estudiante> estudiantes = new ArrayList<>();
    private ArrayList<Taller> talleres = new ArrayList<>();
    private ControlTalleres(){}
    public void creaTaller(String codigo, String nombre, int cupos, Categoria categoria) throws TallerException{
        if(buscaTaller(codigo).isPresent()) throw new TallerException("El taller de código " + codigo + " ya existe.");
        if(cupos <= 0) throw new TallerException("Los cupos no pueden ser menores o iguales a 0.");
        talleres.add(new Taller(codigo, nombre, cupos, categoria));
    }

    public void registraEstudiante(String rut, String nombre){
        buscaEstudiante(rut).ifPresentOrElse(e -> e.setNombre(nombre), ()-> estudiantes.add(new Estudiante(rut, nombre)));
    }

    public boolean inscribeEstudiante(String rut, String codigoTaller) throws TallerException{
        Estudiante e = buscaEstudiante(rut).orElseThrow(()-> new TallerException("El estudiante de rut "+rut+" no existe."));
        Taller t = buscaTaller(codigoTaller).orElseThrow(()-> new TallerException("El taller de código "+codigoTaller+" no existe."));
        if(t.buscaEstudiante(rut).isPresent()) throw new TallerException("El estudiante de rut "+rut+" ya estaba inscrito en el taller.");
        if(t.estaEnEspera(rut)) throw new TallerException("El estudiante de rut "+rut+" está en lista de espera para el taller.");
        if(e.getTalleres().size() >= 3) throw new TallerException("El estudiante de rut "+rut+" está inscrito a 3 tallers.");
        boolean noEstaEnCategoria = true;
        for(Taller tal : e.getTalleres()) {
            if(tal.getCategoria().equals(t.getCategoria())) throw new TallerException("El estudiante ya está inscrito a otro taller de la mistma categoría.");
        }
        if(t.hayCupo()) {
            t.addEstudiante(e);
            return true;
        }
        t.addEnEspera(e);
        return false;
    }

    public void desinscribeEstudiante(String rut, String codigoTaller) throws TallerException{
        Estudiante e = buscaEstudiante(rut).orElseThrow(()-> new TallerException("El estudiante de rut "+rut+" no existe."));
        Taller t = buscaTaller(codigoTaller).orElseThrow(()-> new TallerException("El taller de código "+codigoTaller+" no existe."));
        if(!t.getInscritos().contains(e)) throw new TallerException("El estudiante de rut "+rut+" no estaba inscrito anteriormente.");
        t.removeEstudiante(e);
        t.siguienteEnEspera().ifPresent(estudiante -> t.addEstudiante(estudiante));
    }

    public String[] listaTalleres(){
        if(talleres.isEmpty()) return new String[0];
        String[] listaT = new String[talleres.size()];
        for(int i = 0; i<listaT.length; i++) {
            Taller t = talleres.get(i);
            listaT[i] = t.getCodigo()+";"+t.getNombre()+";"+t.getCategoria()+";"+ (t.getCupos()-t.getInscritos().size())+";"
                    + t.getListaEspera().size();
        }
        return listaT;
    }

    public String[] listaEstudiantesDeTaller(String codigoTaller) throws TallerException{
        Taller t = buscaTaller(codigoTaller).orElseThrow(() -> new TallerException("El taller de código "+codigoTaller+" no existe."));
        if(t.getInscritos().isEmpty()) throw new TallerException("El taller de código "+codigoTaller+" no tiene estudiantes inscritos.");
        String[] listaE = new String[t.getInscritos().size()];
        for(int i = 0; i<listaE.length; i++) {
            Estudiante e = t.getInscritos().get(i);
            listaE[i] = e.toString()+";"+e.getTalleres().size();
        }
        return listaE;
    }

    public String[] listaTalleresDeCategoria(Categoria categoria) throws TallerException{
        ArrayList<Taller> talleresCat = new ArrayList<>();
        for(Taller t : talleres) {
            if(t.getCategoria()==categoria) talleresCat.add(t);
        }
        if(talleresCat.isEmpty()) throw new TallerException("No existen talleres de "+categoria);
        String[] listaTC = new String[talleresCat.size()];
        for(int i = 0; i<listaTC.length; i++) {
            Taller t = talleresCat.get(i);
            listaTC[i] = t.getCodigo()+";"+t.getNombre()+";"+(t.getCupos()-t.getInscritos().size());
        }
        return listaTC;
    }

    public Optional<Taller> buscaTaller(String codigo){
        for(Taller t : talleres) {
            if(t.getCodigo().equals(codigo)) return Optional.of(t);
        }
        return Optional.empty();
    }

    public Optional<Estudiante> buscaEstudiante(String rut){
        for(Estudiante e : estudiantes) {
            if(e.getRut().equals(rut)) return Optional.of(e);
        }
        return Optional.empty();
    }
}

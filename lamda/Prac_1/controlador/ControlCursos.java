package controlador;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.stream.Collectors;

import modelo.*;
import excepciones.*;

public class ControlCursos {
    private static ControlCursos instance = new ControlCursos();
    private HashMap<String, Curso> cursos = new HashMap<>();

    private ControlCursos() {} //Constructor vacio

    public static ControlCursos getInstance() {return instance;} //Retorna single

    public void creaCurso(String codigo, String nombre, Area area, int cupos) throws CursoException {
        if(buscaCurso(codigo).isPresent()) throw new CursoException("El curso de código: "+codigo+" ya existe.");
        if(cupos <= 0) throw new CursoException("Los cupos no pueden ser negativos o cero.");
        cursos.put(codigo, new Curso(codigo, nombre, area, cupos));
    }

    public void inscribe(String codigo, String alumno) throws CursoException {
        Curso c = buscaCurso(codigo).orElseThrow(()-> new CursoException("El curso no existe."));
        if(c.isInscrito(alumno)) throw new CursoException("El alumno ya está inscrito.");
        if(c.getCuposLibres() == 0) throw new CursoException("El curso no tiene cupos disponibles.");
        c.inscribe(alumno);
    }

    public ArrayList<Curso> listaCursos(Area area) {
        return cursos.values()
                .stream()
                .filter(e -> e.getArea() == area)
                .sorted(Comparator.comparing(Curso::getNombre))
                .collect(Collectors.toCollection(ArrayList::new));
    }

    public ArrayList<Curso> listaTodos() {
        return cursos.values()
                .stream()
                .sorted(Comparator.comparing(Curso::getCodigo))
                .collect(Collectors.toCollection(ArrayList::new));
    }

    public ArrayList<Curso> cursosSinCupo() {
        return cursos.values()
                .stream()
                .filter(e -> e.getCuposLibres() == 0)
                .collect(Collectors.toCollection(ArrayList::new));
    }

    public int cuposLibres(String codigo) {
        return buscaCurso(codigo)
                .orElse(new Curso("","",null, 0))
                .getCuposLibres();
    }

    public void guardaObjeta(String archivo) throws CursoException {
        try(ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(archivo))) {
            out.writeObject(cursos);
        } catch (IOException e) {
            throw new CursoException("Error al guardar los datos: "+e.getMessage());
        }
    }

    public void cargaObjetos(String archivo) throws CursoException {
        try(ObjectInputStream iut = new ObjectInputStream(new FileInputStream(archivo))) {
            HashMap<String, Curso> leidos = (HashMap<String, Curso>) iut.readObject();
            this.cursos = leidos;
        } catch (IOException | ClassNotFoundException e) {
            throw new CursoException("Error al cargar los datos: "+e.getMessage());
        }
    }

    public void exportaTexto(String archivo) throws CursoException {
        try (PrintWriter out = new PrintWriter(archivo, "UTF-8")) {
            cursos.values().forEach(c ->
                    out.println(c.getCodigo() + ";" + c.getNombre() + ";" + c.getArea() + ";" + c.getCupos()));
        } catch (IOException e) {
            throw new CursoException("Error al exportar texto: " + e.getMessage());
        }
    }

    public void importaTexto(String archivo) throws CursoException {
        try(Scanner s = new Scanner(new File(archivo), StandardCharsets.UTF_8)) {
            while(s.hasNext()) {
                String[] datos =  s.nextLine().split(";");
                creaCurso(datos[0], datos[1], Area.valueOf(datos[2]), Integer.parseInt(datos[3]));
            }
        } catch(IOException | IllegalArgumentException e) {
            throw new CursoException("Error al importar texto: "+e.getMessage());
        }
    }
    public Optional<Curso> buscaCurso(String codigo) {
        if(cursos.containsKey(codigo)) {
            return Optional.of(cursos.get(codigo));
        }
        return Optional.empty();
    }
}

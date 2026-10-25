package controlador;
import modelo.*;
import excepciones.LigaException;

import java.util.Arrays;
import java.util.Optional;
import java.time.LocalDate;

public class ControlLiga {
    private static ControlLiga instance = new ControlLiga();
    public ControlLiga getInstance() {return instance;}
    private Equipo[] equipos = new Equipo[8];
    private int cantidadEquipos = 0;

    public void creaEquipo(String nombre, LocalDate fechaFundacion) throws LigaException {
        if(buscaEquipo(nombre).isPresent()) throw new LigaException("El equipo " + nombre + " ya existe");
        if(cantidadEquipos < 8) throw new LigaException("El límite de equipos registrados es 8");
        equipos[cantidadEquipos] = new Equipo(nombre, fechaFundacion);
        cantidadEquipos++;
    }

    public void fichaProfesional(String equipo, String nick, Rol rol, int salario) throws LigaException{
        if(buscarEquipoDe(nick).isPresent()) throw new LigaException("El jugador ya pertenece al equipo " + buscarEquipoDe(nick).get().getNombre());
        Equipo e = buscaEquipo(equipo).orElseThrow(()-> new LigaException("El equipo no existe"));
        e.addJugador(new JugadorProfesional(nick, rol, 0, 0, salario));
    }

    public void fichaAmateur(String equipo, String nick, Rol rol, String institucion) throws LigaException {
        if(buscarEquipoDe(nick).isPresent()) throw new LigaException("El jugador ya pertenece al equipo " + buscarEquipoDe(nick).get().getNombre());
        Equipo e = buscaEquipo(equipo).orElseThrow(()-> new LigaException("El equipo no existe"));
        e.addJugador(new JugadorAmateur(nick, rol, 0, 0, institucion));
    }

    public void transfiereJugador(String nick, String equipoDestino) throws LigaException {
        Equipo actual  = buscarEquipoDe(nick).orElseThrow(()-> new LigaException("El jugadorno pertecene a ningun equipo"));
        Equipo equipoDest = buscaEquipo(equipoDestino).orElseThrow(()-> new LigaException("El equipo no existe"));
        if(actual.equals(equipoDest)) throw new LigaException("El jugado ya se encuentra en el equipo");
        actual.removeJugador(buscaJugador(nick).get());
        equipoDest.addJugador(buscaJugador(nick).get());
    }

    public void registraResultado(String nick, boolean victoria) throws LigaException {
        Jugador j = buscaJugador(nick).orElseThrow(()-> new LigaException("El jugador no existe"));
        j.registraResultado(victoria);
    }

    public String consultaJugador(String nick) throws LigaException {
        Jugador j = buscaJugador(nick).orElseThrow(()-> new LigaException("El jugador no existe"));
        return j.toString();
    }

    public String[][] rankingDeEquipos() {
        Equipo[] e = new Equipo[cantidadEquipos];
        if(e.length == 0) return new String[0][0];
        for(int i = 0; i<cantidadEquipos; i++) {
            e[i] = equipos[i];
        }
        Arrays.sort(e, (e1, e2) -> Integer.compare(e2.calculaPuntaje(), e1.calculaPuntaje()));
        String[][] matriz = new String[cantidadEquipos][3];
        for(int i = 0; i<cantidadEquipos; i++) {
            matriz[i][0] = String.valueOf(i+1) +";";
            matriz[i][1] = e[i].getNombre() +";";
            matriz[i][2] = String.valueOf(e[i].calculaPuntaje());
        }
        return matriz;
    }

    public String[][] rankingDeJugadores() {
        int totalJugadores = 0;
        for (int i = 0; i < cantidadEquipos; i++) {
            totalJugadores += equipos[i].getJugadores().length;
        }

        if (totalJugadores == 0) return new String[0][0];

        Jugador[] todos = new Jugador[totalJugadores];
        int pos = 0;
        for (int i = 0; i < cantidadEquipos; i++) {
            Jugador[] jugEquipo = equipos[i].getJugadores();
            for (int j = 0; j < equipos[i].getJugadores().length; j++) {
                todos[pos] = jugEquipo[j];
                pos++;
            }
        }

        for (int i = 0; i < totalJugadores - 1; i++) {
            for (int j = 0; j < totalJugadores - 1 - i; j++) {
                if (todos[j].calculaPuntaje() < todos[j + 1].calculaPuntaje()) {
                    Jugador temp = todos[j];
                    todos[j] = todos[j + 1];
                    todos[j + 1] = temp;
                }
            }
        }

        String[][] matriz = new String[totalJugadores][3];
        for (int i = 0; i < totalJugadores; i++) {
            matriz[i][0] = String.valueOf(i + 1) + ";";
            matriz[i][1] = todos[i].getNick() + ";";
            matriz[i][2] = String.valueOf(todos[i].calculaPuntaje());
        }

        return matriz;
    }

    //public void guarda()
    private Optional<Equipo> buscaEquipo(String nombre) {
        for(int i = 0; i<cantidadEquipos; i++) {
            if(equipos[i].getNombre().equals(nombre)) return Optional.of(equipos[i]);
        }
        return Optional.empty();
    }

    private Optional<Jugador> buscaJugador(String nick) {
        for(int i = 0; i<cantidadEquipos; i++) {
            Optional<Jugador> j = equipos[i].buscaJugador(nick);
            if(j.isPresent()) {
                return j;
            }
        }
        return Optional.empty();
    }

    private Optional<Equipo> buscarEquipoDe(String nick) {
            for(int i = 0; i<cantidadEquipos; i++) {
                if(equipos[i].buscaJugador(nick).isPresent()) {
                    return Optional.of(equipos[i]);
                }
            }
        return Optional.empty();
    }


}

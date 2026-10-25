package modelo;
import java.util.ArrayList;
import java.time.LocalDate;
import java.util.Optional;
import java.time.format.DateTimeFormatter;

public class Equipo implements Evaluable{
    private String nombre;
    private LocalDate fechaFundacion;
    private final Jugador[] jugadores = new Jugador[6];
    private  int cantidadDeJugadores = 0;

    public Equipo(String nombre, LocalDate fechaFundacion) {
        this.nombre = nombre;
        this.fechaFundacion = fechaFundacion;
    }

    @Override
    public String getNombre() {return nombre;}
    public LocalDate getFechaFundacion() {return fechaFundacion;}
    public Jugador[] getJugadores() {return jugadores;}

    public void addJugador(Jugador j) {
        if(cantidadDeJugadores < 6) {
            jugadores[cantidadDeJugadores] = j;
            cantidadDeJugadores++;
        }
    }
    public void removeJugador(Jugador j) {
        if(j == null || cantidadDeJugadores == 0) return;
        for(int i = 0; i<cantidadDeJugadores; i++) {
            if(jugadores[i].getNick().equals(j.getNick())) {
                jugadores[i] = jugadores[cantidadDeJugadores-1];
                jugadores[cantidadDeJugadores-1] = null;
                cantidadDeJugadores--;
                break;
            }
        }
    }

    public Optional<Jugador> buscaJugador(String nick) {
        for(int i = 0; i<cantidadDeJugadores; i++) {
            if(jugadores[i].getNick().equals(nick)) {
                return Optional.of(jugadores[i]);
            }
        }
        return Optional.empty();
    }

    @Override
    public int calculaPuntaje() {
        int puntos = 0;
        boolean duelista = false;
        boolean centinela = false;
        boolean controlador = false;
        boolean iniciador = false;
        for(Jugador jugador : jugadores) {
            if(jugador!=null) {
                Rol rol = jugador.getRol();
                switch (rol) {
                    case DUELISTA -> duelista = true;
                    case CENTINELA -> centinela = true;
                    case CONTROLADOR -> controlador = true;
                    case INICIADOR -> iniciador = true;
                }
                puntos += jugador.calculaPuntaje();
            }
        }
        return puntos + (duelista && centinela && controlador && iniciador ? 15 : 0);
    }

    @Override
    public String toString() {
        String inicio = nombre + ";" + fechaFundacion.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) + ";";
        String res = "";
        if(cantidadDeJugadores > 0) {
            for(int i = 0; i<cantidadDeJugadores; i++) {
                res += jugadores[i].toString();
               if(i <cantidadDeJugadores -1) res += ",";
            }
        }
        return inicio+res;
    }
}

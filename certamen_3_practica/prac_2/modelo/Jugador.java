package modelo;

public abstract class Jugador implements Evaluable{
    private String nick;
    private Rol rol;
    private int victorias;
    private int derrotas;

    public Jugador(String nick, Rol rol, int vic, int der) {
        this.nick = nick;
        this.rol = rol;
        this.victorias = vic;
        this.derrotas = der;
    }

    public String getNick() {return nick;}
    public Rol getRol() {return rol;}
    public int getVictorias() {return victorias;}
    public int getDerrotas() {return derrotas;}
    @Override
    public String getNombre(){return nick;}

    public void registraResultado(boolean victoria) {
       this.victorias += victoria ? 1 : 0;
       this.derrotas += victoria ? 0 : 1;
    }

    @Override
    public String toString() {
        return nick + ";" + rol + ";" + victorias + ";" + derrotas;
    }
}

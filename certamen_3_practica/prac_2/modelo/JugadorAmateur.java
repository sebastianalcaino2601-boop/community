package modelo;

public class JugadorAmateur extends Jugador {
    private String institucion;

    public JugadorAmateur(String nick, Rol rol, int vic, int der, String institucion) {
        super(nick, rol, vic, der);
        this.institucion = institucion;
    }

    public String getInstitucion() {return institucion;}

    @Override
    public int calculaPuntaje() {
        return getVictorias()*3 + getDerrotas();
    }

    @Override
    public String toString() {
        return "AMA;" + super.toString();
    }
}

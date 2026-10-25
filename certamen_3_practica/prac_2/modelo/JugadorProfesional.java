package modelo;

public class JugadorProfesional extends Jugador{
    private int salarioMensual;

    public JugadorProfesional(String nick, Rol rol, int vic, int der, int salario) {
        super(nick, rol, vic, der);
        this.salarioMensual = salario;
    }

    public int getSalarioMensual() {return salarioMensual;}

    @Override
    public int calculaPuntaje() {
        int total = getVictorias() + getDerrotas();
        return (getVictorias() * 5 + getDerrotas()) + (total >= 10 && ((double) getVictorias() / total) >= 0.7 ? 10 : 0);
    }

    @Override
    public String toString() {
        return "PRO;" + super.toString();
    }
}

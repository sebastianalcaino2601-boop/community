package controlador;
import modelo.*;
import java.util.ArrayList;
import java.util.

public class ControladorMantenimiento {
    private static ControladorMantenimiento instance = new ControladorMantenimiento();
    public static ControladorMantenimiento getInstance() {return instance;}

    private ArrayList<Tecnico> tecnicos = new ArrayList<>();
    private ArrayList<Mantenimiento> mantenimientos = new ArrayList<>();

    private ControladorMantenimiento() {}


}

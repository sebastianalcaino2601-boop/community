package controlador;
import modelo.*;
import java.util.ArrayList;
public class Controlador {
    private static Controlador instance = new Controlador();
    public static Controlador getInstance() {return instance;}
    private ArrayList<Pizza> pizzas= new ArrayList<>();
    private ArrayList<Ingrediente> ingredientes= new ArrayList<>();
    private Controlador(){}

    public String[][] buscarCon(String nombreIngrediente) {
        Ingrediente ingrediente = null;
        for(Ingrediente  i : ingredientes) {
            if(i.getNombre().equals(nombreIngrediente)) ingrediente = i; break;
        }
        if(ingrediente == null) return new String[0][0];
        String[][] matriz = new String[ingredientes.size()][2];


        for(int i = 0; i<matriz.length; i++) {
            matriz[i][0] = ingrediente.getNombre();
            matriz[i][1] = String.valueOf(ingrediente.getCosto());
        }
        return matriz;
    }

    public void agregaPizza(String nombre, double precioVenta) throws PrecioDeVentaNegativoException {
        pizzas.add(new Pizza(nombre, precioVenta));
    }

    public boolean eliminaPizza(String nombre) {
        for(Pizza p : pizzas) {
            if(p.getNombre().equals(nombre)) {
                pizzas.remove(p);
                return true;
            }
        }
        return false;
    }

    public String[] buscaPizzaPorNombre(String nombre) {
        String[] pizzaDatos = new String[2];
        pizzaDatos[0] = "no existe la pizza";
        pizzaDatos[1] = "";
        for(Pizza p : pizzas) {
            if(p.getNombre().equals(nombre)) {
                pizzaDatos[0] = p.getNombre();
                pizzaDatos[1] = String.valueOf(p.getPrecioVenta());
            }
        }
        return pizzaDatos;
    }
}

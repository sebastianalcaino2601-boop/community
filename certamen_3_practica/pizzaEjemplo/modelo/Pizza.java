package modelo;
import java.util.ArrayList;
public class Pizza {
    private String nombre;
    private double precioVenta;
    private ArrayList<Ingrediente> ingredientes;

    public Pizza(String nombre, double precioVenta) throws PrecioDeVentaNegativoException {
        if (precioVenta < 0) throw new PrecioDeVentaNegativoException("El precio de venta no puede ser menor a 0");
        this.nombre = nombre;
        this.precioVenta = precioVenta;
        this.ingredientes = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecioVenta() {
        return precioVenta;
    }

    public void setPrecioVenta(double precioVenta) {
        this.precioVenta = precioVenta;
    }

    public ArrayList<Ingrediente> getIngredientes() {
        return ingredientes;
    }

    public void setIngredientes(ArrayList<Ingrediente> ingredientes) {
        this.ingredientes = ingredientes;
    }

    public void agregaIngrediente(Ingrediente i){
        if(i != null && !ingredientes.contains(i)) {
            ingredientes.add(i);
            i.addPizza(this);
        }

    }

    public void eliminaIngrediente(Ingrediente i){
        if(i != null && ingredientes.contains(i)) {
            ingredientes.remove(i);
            i.removePizza(this);
        }
    }

    public int totalDeIngrediente() {
        return ingredientes.size();
    }

    public Ingrediente obtenerIngrediente(int pos) throws IngredienteNoEncontradoExeception {
        if(ingredientes.get(pos) == null || pos >= ingredientes.size()) throw new IngredienteNoEncontradoExeception("El ingrediente no existe");
        return ingredientes.get(pos);
    }
}

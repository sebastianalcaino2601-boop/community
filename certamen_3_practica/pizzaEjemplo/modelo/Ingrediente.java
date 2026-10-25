package modelo;
import java.util.ArrayList;
public class Ingrediente {
    private String nombre;
    private int gramos;
    private double costo;
    private ArrayList<Pizza> pizzas;

    public Ingrediente(String nombre, int gramos, double costo, ArrayList<Pizza> pizzas) {
        this.nombre = nombre;
        this.gramos = gramos;
        this.costo = costo;
        this.pizzas = pizzas;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getGramos() {
        return gramos;
    }

    public void setGramos(int gramos) {
        this.gramos = gramos;
    }

    public double getCosto() {
        return costo;
    }

    public void setCosto(double costo) {
        this.costo = costo;
    }

    public ArrayList<Pizza> getPizzas() {
        return pizzas;
    }

    public void setPizzas(ArrayList<Pizza> pizzas) {
        this.pizzas = pizzas;
    }

    public int totalPizzas() {
        return pizzas.size();
    }

    public Pizza getPizza(int pos) {
        return pizzas.get(pos);
    }

    public void addPizza(Pizza pizza) {
        if(pizza != null && !pizzas.contains(pizza)) {
            pizzas.add(pizza);
            pizza.agregaIngrediente(this);
        }
    }

    public void removePizza(Pizza pizza){
        if(pizza != null && pizzas.contains(pizza)) {
            pizzas.remove(pizza);
            pizza.eliminaIngrediente(this);
        }
    }
}

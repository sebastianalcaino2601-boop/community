package vista;
import modelo.*;
import excepciones.*;
import controlador.*;
import persistencia.*;
import java.util.Scanner;
import java.io.*;
import java.time.*;

public class MenuTaller {
    private Scanner s = new Scanner(System.in);
    private ControlTaller control = ControlTaller.getInstancia();

    public static void main(String[] args) {
        MenuTaller menu = new MenuTaller();
        menu.menu();
    }

    public void menu(){
        int op = 0;
        while(op != 4){
            System.out.println("\nMENÚ DE OPCIONES");
            System.out.println("1. Crear taller");
            System.out.println("2. Inscribir participante");
            System.out.println("3. Listar talleres");
            System.out.println("4. Salir");
            System.out.print("Elija una opción: ");

            op = s.nextInt();
            s.nextLine();

            switch(op){
                case 1:
                    creaTaller();
                    break;
                case 2:
                    inscribir();
                    break;
                case 3:
                    listarTalleres();
                    break;
            }
        }
    }

    private void creaTaller(){
        try{
            System.out.print("Codigo: ");
            String codigo =  s.nextLine();
            System.out.print("Nombre: ");
            String nombre = s.nextLine();
            System.out.print("Fecha (dd/MM/yyyy): ");
            LocalDate fecha = LocalDate.parse(s.nextLine());
            int cupos = Integer.parseInt(s.nextLine());

            control.crearTaller(codigo, nombre, fecha, cupos);
            System.out.println("Taller creado correctamente");


        }catch(TallerException | IOException e){
            System.out.println("Error al crear el taller" + e.getMessage());
        }
    }

    private void inscribir(){
        try{
            System.out.print("Codigo del taller: ");
            String codigo = s.nextLine();
            System.out.print("Rut: ");
            String rut = s.nextLine();
            System.out.print("Nombre: ");
            String nombre = s.nextLine();
            System.out.print("Correo: ");
            String correo = s.nextLine();
            control.inscribir(codigo, rut, nombre, correo);
        }catch(TallerException | IOException e){
            System.out.println("Error al inscribir el taller" + e.getMessage());
        }
    }

    private void listarTalleres(){
        String[] talleres = control.listarTalleres();
        if(talleres.length == 0){
            System.out.println("No existen talleres registrados");
            return;
        }

        System.out.println("\nLISTADO DE TALLERES");
        System.out.println("Código; Nombre; Fecha; Inscritos");

        for(String t : talleres){
            System.out.println(t);
        }

    }
}

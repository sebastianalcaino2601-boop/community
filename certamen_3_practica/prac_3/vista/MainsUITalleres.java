package vista;
import excepciones.TallerException;
import modelo.*;
import controlador.ControlTalleres;
import excepciones.LigaException;
import java.util.Scanner;

public class MainsUITalleres {
    private Scanner s = new Scanner(System.in);
    private ControlTalleres control = ControlTalleres.getInstance();
    private static MainsUITalleres instance = new MainsUITalleres();
    public static MainsUITalleres getInstance(){return instance;}

    public void menu() {
        int op = 0;
        do{
            System.out.println("""
                    1. Crear taller
                    2. Registrar estudiante
                    3. Incribir estudiante a taller
                    4. Desinscribir estudiante de taller
                    5. Listar talleres
                    6. Listar estudiantes de un taller
                    7. Listar talleres de una categoría específica
                    8. Salir
                    """);
            switch (op) {
                case 1 -> creaTaller();
                case 2 -> registraEstudiante();
                case 3 -> inscribeEstudiante();
                case 4 -> desinscribeEstudiante();
                case 5 -> listaTalleres();
                case 6 -> listaEstudiantesDeTaller();
                case 7 -> listaTalleresDeCategoria();
                case 8 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción inválida");
            }
            System.out.print("Ingrese opción: ");op = s.nextInt();s.nextLine();
        }while(op !=8);
    }

    public void creaTaller() {
        System.out.print("Ingrese código: "); String cod = s.next();
        System.out.print("Ingrese nombre: "); String nom = s.nextLine();
        System.out.print("Ingrese cupos: "); int cupos = s.nextInt();
        System.out.print("Ingrese categoría (DEPORTE, ARTE, TECNOLOGIA O IDIOMAS): "); Categoria cat = Categoria.valueOf(s.next().toUpperCase());

        try{
            control.creaTaller(cod, nom, cupos, cat);
        } catch(TallerException e) {
            System.out.println("Error al crear el taller: " + e.getMessage());
        }
    }

    public void registraEstudiante(){
        System.out.print("Ingrese rut: "); String rut = s.next();
        System.out.print("Ingrese nombre: "); String nombre = s.nextLine();
        control.registraEstudiante(rut, nombre);
    }

    public void inscribeEstudiante(){
        System.out.print("Ingrese rut: "); String rut = s.next();
        System.out.print("Ingrese código: "); String cod  = s.next();

        try {
            if(control.inscribeEstudiante(rut, cod)) {
                System.out.println("Estudiante inscrito exitosamente.");
            } else {
                System.out.println("El estudiante quedo en lista de espera.");
            }
        } catch (TallerException e) {
            System.out.println("Error al inscribir estudiante: " + e.getMessage());
        }
    }

    public void desinscribeEstudiante(){
        System.out.print("Ingrese rut: "); String rut = s.next();
        System.out.print("Ingrese código: "); String cod  = s.next();

        try{
            control.desinscribeEstudiante(rut, cod);
        } catch(TallerException e) {
            System.out.println("Error al desinscribir estudiante: " + e.getMessage());
        }
    }

    public void listaTalleres() {
        String[] listT = control.listaTalleres();

        System.out.println("LISTADO DE TALLERES");
        System.out.printf("%-10s %-30s %-15s %-12s %-10s%n", "Código", "Nombre", "Categoría", "Cupos libres", "En espera");
        for (String linea : listT) {
            String[] datos = linea.split(";");
            System.out.printf("%-10s %-30s %-15s %-12s %-10s%n", datos[0], datos[1], datos[2], datos[3], datos[4]);
        }
    }

    public void listaEstudiantesDeTaller() {
        System.out.print("Ingrese el código del taller: ");
        String codigoTaller = s.next();

        try {
            String[] listE = control.listaEstudiantesDeTaller(codigoTaller);

            System.out.println("ESTUDIANTES DEL TALLER: " + codigoTaller);
            System.out.printf("%-12s %-30s %-15s%n", "RUT", "Nombre", "N° Talleres");
            for (String linea : listE) {
                String[] datos = linea.split(";");
                System.out.printf("%-12s %-30s %-15s%n", datos[0], datos[1], datos[2]);
            }
        } catch (TallerException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void listaTalleresDeCategoria() {
        System.out.print("Ingrese la categoría (DEPORTES, CULTURA, TECNOLOGIA, ARTE): ");
        String catStr = s.next().toUpperCase();

        try {
            Categoria categoria = Categoria.valueOf(catStr);
            String[] listTC = control.listaTalleresDeCategoria(categoria);

            System.out.println("TALLERES DE LA CATEGORÍA: " + categoria);
            System.out.printf("%-10s %-30s %-12s%n", "Código", "Nombre", "Cupos libres");
            for (String linea : listTC) {
                String[] datos = linea.split(";");
                System.out.printf("%-10s %-30s %-12s%n", datos[0], datos[1], datos[2]);
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: La categoría ingresada no existe.");
        } catch (TallerException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

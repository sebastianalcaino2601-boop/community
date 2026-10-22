package vista;
import controlador.ControladorMantenimiento;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
import excepciones.MantenimientoException;
import modelo.EstadoTecnico;

public class UIMantenimiento {
    private ControladorMantenimiento controlador;
    private Scanner s;
    private static UIMantenimiento instance = new UIMantenimiento();
    public static UIMantenimiento getInstance() {return instance;}
    private static final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private UIMantenimiento() {
        this.s = new Scanner(System.in);
        this.controlador = ControladorMantenimiento.getInstance();
    }

    public void mostrarMenu() {
        int op = 0;
        do {
            System.out.println("""
                    ===MENU DE OPCIONES===
                    1. Crear técnico
                    2. Crear preventivo
                    3. Crear correctivo
                    4. Finaliazar mantenimiento
                    5. Guardar datos
                    6. Cargar datos
                    7. Salir
                    """);
            System.out.println("Ingrese opción: ");
            op = s.nextInt();
            s.nextLine();
            switch(op) {
                case 1 -> agregarTecnico();
                case 2 -> agregarPreventivo();
                case 3 -> agregaCorrectivo();
                case 4 -> finalizarMantenimiento();
                case 5 -> guardarEnArchivo();
                case 6 -> cargarDesdeArchivo();
                case 7 -> System.out.println("Saliendo...");
                default -> System.out.println("Error: Opción inválida");
            }
        }while(op != 7);
    }

    public void agregarTecnico() {
        System.out.println("Ingrese rut: "); String rut = s.next();
        System.out.println("Ingrese nombre: "); String nombre = s.next();
        System.out.println("Ingrese estado del técnico: "); EstadoTecnico estado = EstadoTecnico.valueOf(s.next().toUpperCase());
        try{
            controlador.agregaTecnico(rut, nombre, estado);
            System.out.println("Técnico agregado exitosamente.");
        } catch (MantenimientoException e) {
            System.out.println("Error al crear el técnico: ");
            System.err.println(e.getMessage());
        }
    }

    public void agregarPreventivo() {
        System.out.println("Ingrese codigo: "); String codigo = s.next();
        System.out.println("Ingrese fecha (dd/MM/yyyy): "); String fecha = s.next();
        LocalDate fech = LocalDate.parse(fecha, dtf);
        System.out.println("Ingrese costo por hora: "); int costoH = s.nextInt();
        System.out.println("Ingrese cantidad de horas: "); int horas = s.nextInt();
        System.out.println("¿Incluye repuestos?"); String resp = s.next();
        boolean rep = (resp.equalsIgnoreCase("si")) ? true : false;
        System.out.println("Ingrese rut del técnico: "); String rut = s.next();

        try {
            controlador.agregaPreventivo(codigo, fech, costoH, horas, rep, rut);
            System.out.println("Preventivo creado exitosamente");
        } catch (MantenimientoException e ) {
            System.out.println("Error al crear el preventivo: ");
            System.err.println(e.getMessage());
        }
    }

    public void agregaCorrectivo() {
        System.out.println("Ingrese codigo: "); String codigo = s.next();
        System.out.println("Ingrese fecha (dd/MM/yyyy): "); String fecha = s.next();
        LocalDate fech = LocalDate.parse(fecha, dtf);
        System.out.println("Ingrese costo por hora: "); int costoH = s.nextInt();
        System.out.println("Ingrese cantidad de horas: "); int horas = s.nextInt();
        System.out.println("Ingrese rut del técnico: "); String rut = s.next();
        System.out.println("Ingrese costo de repuestos: "); int costoResp = s.nextInt();

        try {
            controlador.agregaCorrectivo(codigo, fech, costoH, horas, rut, costoResp);
            System.out.println("Correctivo creado exitosamente");
        } catch (MantenimientoException e ) {
            System.out.println("Error al crear el correctivo: ");
            System.err.println(e.getMessage());
        }
    }

    public void finalizarMantenimiento() {
        System.out.println("Ingrese código: "); String codigo = s.next();

        try{
            controlador.finalizarMantenimiento(codigo);
            System.out.println("Finalización exitosa");
        } catch (MantenimientoException e ) {
            System.out.println("Error al finalizar mantenimiento: ");
            System.err.println(e.getMessage());
        }
    }

    public void guardarEnArchivo() {
        System.out.println("Ingrese ruta: "); String ruta = s.next();

        try {
            controlador.guardarEnArchivo(ruta);
            System.out.println("Guardado exitoso");
        } catch (MantenimientoException e ) {
            System.out.println("Error al guardar los datos: ");
            System.err.println(e.getMessage());
        }
    }

    public void cargarDesdeArchivo() {
        System.out.println("Ingrese ruta: "); String ruta = s.next();

        try{
            controlador.cargarDesdeArchivo(ruta);
            System.out.println("Carga exitosa");
        } catch (MantenimientoException e ) {
            System.out.println("Error al cargar los datos: ");
            System.err.println(e.getMessage());
        }
    }
}

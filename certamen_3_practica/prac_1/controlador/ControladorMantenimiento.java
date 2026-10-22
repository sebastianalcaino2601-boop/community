package controlador;
import modelo.*;
import excepciones.MantenimientoException;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.DateTimeException;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Optional;
import java.time.LocalDate;
import java.io.PrintStream;

public class ControladorMantenimiento {
    private static ControladorMantenimiento instance = new ControladorMantenimiento();
    public static ControladorMantenimiento getInstance() {return instance;}
    private ArrayList<Tecnico> tecnicos = new ArrayList<>();
    private ArrayList<Mantenimiento> mantenimientos = new ArrayList<>();
    private ControladorMantenimiento() {}
    private static final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public void agregaTecnico(String rut, String nombre, EstadoTecnico estado) throws MantenimientoException {
        if(buscarTecnicoPorRut(rut).isPresent()) {
            throw new MantenimientoException("El técnico ya existe");
        }
        tecnicos.add(new Tecnico(rut, nombre, estado));
    }

    public void agregaPreventivo(String codigo, LocalDate fecha, int costoHora, int horas, boolean incluyeRepuestos, String rutTecnico) throws MantenimientoException {
        if(buscarMantenimientoPorCodigo(codigo).isPresent()) {
            throw new MantenimientoException("El preventivo ya existe");
        }
        Tecnico t = buscarTecnicoPorRut(rutTecnico).orElseThrow(()-> new MantenimientoException("El técnico no existe"));
        if(t.getEstado() == EstadoTecnico.EN_TERRENO) {throw new MantenimientoException("El ténico no se encuentra disponible.");}
        mantenimientos.add(new Preventivo(codigo, fecha, costoHora, horas, t, incluyeRepuestos));
        t.setEstado(EstadoTecnico.EN_TERRENO);
    }

    public void agregaCorrectivo(String codigo,LocalDate fecha, int costoHora, int horas, String rutTecnico, int costoRespuestos) throws MantenimientoException {
        if(buscarMantenimientoPorCodigo(codigo).isPresent()) {
            throw new MantenimientoException("El correctivo ya existe");
        }
        Tecnico t = buscarTecnicoPorRut(rutTecnico).orElseThrow(()-> new MantenimientoException("El técnico no existe"));
        if(t.getEstado() == EstadoTecnico.EN_TERRENO) {throw new MantenimientoException("El ténico no se encuentra disponible.");}
        mantenimientos.add(new Correctivo(codigo, fecha, costoHora, horas, t, costoRespuestos));
        t.setEstado(EstadoTecnico.EN_TERRENO);
    }

    public void finalizarMantenimiento(String codigo) throws MantenimientoException {
        Mantenimiento m = buscarMantenimientoPorCodigo(codigo).orElseThrow(()-> new MantenimientoException("El mantenimiento no existe."));
        Tecnico tecnico = m.getTecnicoAsignado();

        tecnico.setEstado(EstadoTecnico.DISPONIBLE);
    }

    public void guardarEnArchivo(String ruta) throws MantenimientoException {
        if(ruta == null) {
            throw new MantenimientoException("La ruta debe ser válida");
        }

        try(PrintStream ps = new PrintStream(new File(ruta))) {
            for(Tecnico t : tecnicos) {
                ps.println(t.toString());
            }

            for(Mantenimiento m : mantenimientos) {
                ps.println(m.toString());
            }
        } catch(IOException e) {
            throw new MantenimientoException("Error al guardar los datos: " + e.getMessage());
        }
    }

    public void cargarDesdeArchivo(String ruta) throws MantenimientoException {
        if(ruta == null) {throw new MantenimientoException("La ruta debe ser válida");}

        File arch = new File(ruta);
        if(!arch.exists()) {throw new MantenimientoException("El archivo no existe en la ruta indicada.");}
        try(Scanner s = new Scanner(arch)) {
            while(s.hasNextLine()) {
                String line = s.nextLine();
                if(!line.trim().isEmpty()) {
                    String[] datos = line.split(";");

                    switch (datos[0]) {
                        case "TECNICO" -> {
                            String rut = datos[1];
                            String nombre = datos[2];
                            EstadoTecnico estado = EstadoTecnico.valueOf(datos[3]);
                            tecnicos.add(new Tecnico(rut, nombre, estado));
                        }
                        case "PREVENTIVO" -> {
                            String codigo = datos[1];
                            LocalDate fecha = LocalDate.parse(datos[2], dtf);
                            int costoH = Integer.parseInt(datos[3]);
                            int horas = Integer.parseInt(datos[4]);
                            String rutTec = datos[5];
                            Tecnico t = buscarTecnicoPorRut(datos[5]).orElseThrow(()-> new MantenimientoException("Ténico no encontrado."));
                            boolean incluyeRepuestos = Boolean.parseBoolean(datos[6]);
                            mantenimientos.add(new Preventivo(codigo,fecha, costoH, horas, t, incluyeRepuestos));
                        }
                        case "CORRECTIVO" -> {
                            String codigo = datos[1];
                            LocalDate fecha = LocalDate.parse(datos[2], dtf);
                            int costoH = Integer.parseInt(datos[3]);
                            int horas = Integer.parseInt(datos[4]);
                            String rutTec = datos[5];
                            Tecnico t = buscarTecnicoPorRut(datos[5]).orElseThrow(()-> new MantenimientoException("Ténico no encontrado."));
                            int costoRepuestos = Integer.parseInt(datos[6]);
                            mantenimientos.add(new Correctivo(codigo,fecha, costoH, horas, t, costoRepuestos));
                        }
                        default -> throw new MantenimientoException("El tipo de registro es inválido.");
                    }
                }
            }
        } catch (FileNotFoundException e) {
            throw new MantenimientoException("No se localizo el archivo: " + e.getMessage());
        } catch (NumberFormatException e) {
            throw new MantenimientoException("El formato de números no es compatible: " + e.getMessage());
        } catch (DateTimeException e) {
            throw new MantenimientoException("Estado inválido: " + e.getMessage());
        }
    }

    public Optional<Tecnico> buscarTecnicoPorRut(String rut) {
        for(Tecnico t : tecnicos) {
            if(t.getRut().equals(rut)) {
                return Optional.of(t);
            }
        }
        return Optional.empty();
    }

    public Optional<Mantenimiento> buscarMantenimientoPorCodigo(String codigo) {
        for(Mantenimiento m : mantenimientos) {
            if(m.getCodigo().equals(codigo)) {
                return Optional.of(m);
            }
        }
        return Optional.empty();
    }
}

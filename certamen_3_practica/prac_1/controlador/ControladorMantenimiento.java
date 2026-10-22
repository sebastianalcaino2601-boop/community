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
        if (ruta == null || ruta.trim().isEmpty()) {
            throw new MantenimientoException("La ruta debe ser válida");
        }

        File arch = new File(ruta);
        if (!arch.exists()) {
            throw new MantenimientoException("El archivo no existe en la ruta indicada.");
        }

        try (Scanner s = new Scanner(arch)) {
            s.useDelimiter("[;|\\r|\\n|\\s]+");

            while (s.hasNext()) {
                String tipo = s.next();

                switch (tipo.toUpperCase()) {
                    case "TECNICO" -> {
                        String rut = s.next();
                        String nombre = s.next();
                        EstadoTecnico estado = EstadoTecnico.valueOf(s.next().toUpperCase());

                        if (buscarTecnicoPorRut(rut).isEmpty()) {
                            tecnicos.add(new Tecnico(rut, nombre, estado));
                        }
                    }
                    case "PREVENTIVO" -> {
                        String codigo = s.next();
                        LocalDate fecha = LocalDate.parse(s.next(), dtf);
                        int costoH = s.nextInt();
                        int horas = s.nextInt();
                        boolean incluyeRepuestos = s.nextBoolean();
                        String rutTec = s.next();

                        Tecnico t = buscarTecnicoPorRut(rutTec).orElseThrow(() -> new MantenimientoException("Técnico no encontrado."));

                        if (buscarMantenimientoPorCodigo(codigo).isEmpty()) {
                            mantenimientos.add(new Preventivo(codigo, fecha, costoH, horas, t, incluyeRepuestos));
                        }
                    }
                    case "CORRECTIVO" -> {
                        String codigo = s.next();
                        LocalDate fecha = LocalDate.parse(s.next(), dtf);
                        int costoH = s.nextInt();
                        int horas = s.nextInt();
                        int costoRepuestos = s.nextInt();
                        String rutTec = s.next();

                        Tecnico t = buscarTecnicoPorRut(rutTec).orElseThrow(() -> new MantenimientoException("Técnico no encontrado."));

                        if (buscarMantenimientoPorCodigo(codigo).isEmpty()) {
                            mantenimientos.add(new Correctivo(codigo, fecha, costoH, horas, t, costoRepuestos));
                        }
                    }
                    default -> throw new MantenimientoException("El tipo de registro es inválido: " + tipo);
                }
            }
        } catch (FileNotFoundException e) {
            throw new MantenimientoException("No se localizo el archivo: " + e.getMessage());
        } catch (InputMismatchException | NumberFormatException e) {
            throw new MantenimientoException("El formato de números o booleanos no es compatible: " + e.getMessage());
        } catch (DateTimeParseException e) {
            throw new MantenimientoException("Formato de fecha inválido en el archivo: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            throw new MantenimientoException("Estado de técnico o tipo de registro inválido: " + e.getMessage());
        } catch (NoSuchElementException e) {
            throw new MantenimientoException("El archivo terminó inesperadamente o le faltan campos.");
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

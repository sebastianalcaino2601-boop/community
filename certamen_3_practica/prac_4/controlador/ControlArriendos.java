package controlador;
import modelo.*;
import excepciones.*;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Optional;

public class ControlArriendos {
    private static ControlArriendos instance = new ControlArriendos();
    public static ControlArriendos getInstance() {return instance;}
    private ControlArriendos(){}
    private ArrayList<Vehiculo> vehiculos = new ArrayList<>();
    private ArrayList<Cliente> clientes = new ArrayList<>();

    public void registraAuto(String patente, String marca, int tarifaDiaria, LocalDate fechaUltimaRevision, int pasajeros)throws ArriendoException {
        if(buscaVehiculo(patente).isPresent()) throw new ArriendoException("El auto de patente "+patente+" ya existe.");
        if(tarifaDiaria<=0) throw new ArriendoException("La tarifa debe ser mayor a cero.");
        if(fechaUltimaRevision.isAfter(LocalDate.now())) throw new ArriendoException("La fecha de la última de revisión no puede ser futura.");
        vehiculos.add(new Auto(patente, marca, tarifaDiaria, fechaUltimaRevision, pasajeros));
    }

    public void registraCamion(String patente, String marca, int tarifaDiaria, LocalDate fechaUltimaRevision, int capacidadToneladas) throws ArriendoException {
        if(buscaVehiculo(patente).isPresent()) throw new ArriendoException("El camión de patente "+patente+" ya existe.");
        if(tarifaDiaria<=0) throw new ArriendoException("La tarifa debe ser mayor a cero.");
        if(fechaUltimaRevision.isAfter(LocalDate.now())) throw new ArriendoException("La fecha de la última de revisión no puede ser futura.");
        vehiculos.add(new Camion(patente, marca, tarifaDiaria, fechaUltimaRevision, capacidadToneladas));
    }

    public void registraCliente(String rut, String nombre, LocalDate fechaNacimiento, LocalDate fechaVencLicencia) throws ClienteException {
        Optional<Cliente> optC = buscaCliente(rut);
        if(optC.isPresent()) {
            Cliente c = optC.get();
            if(!fechaVencLicencia.isAfter(c.getFechaVencLicencia())) {
                throw new ClienteException("La fecha de vencimiento de licencia debe ser después de la actual");
            }
        } else {
            if(Period.between(fechaNacimiento, LocalDate.now()).getYears() < 18) {
                throw new ClienteException("El cliente debe de tener almenos 18 años.");
            }
        }
        optC.ifPresentOrElse(c -> c.setFechaVencLicencia(fechaVencLicencia), ()-> clientes.add(new Cliente(rut, nombre, fechaNacimiento, fechaVencLicencia)));
    }

    public int arrienda(String rut, String patente, LocalDate inicio, LocalDate termino) throws ArriendoException, ClienteException {
        Cliente c = buscaCliente(rut).orElseThrow(()-> new ArriendoException("No existe el cliente."));
        Vehiculo v = buscaVehiculo(patente).orElseThrow(()-> new ArriendoException("El vehículo no existe."));
        if(inicio.isBefore(LocalDate.now())) throw new ArriendoException("La fecha de inicio no puede ser anterior a hoy.");
        if(termino.isBefore(inicio)) throw new ArriendoException("La fecha de termino no puede ser anterior al inicio.");
        if(ChronoUnit.DAYS.between(inicio, termino)>30) throw new ArriendoException("El arriendo no puede durar más de 30 días.");
        if(!v.isRevisionVigente(termino)) throw new ArriendoException("La revisión técnica se encontrara vencida antes del termino del arriendo.");
        if(!v.isDisponible(inicio,termino)) throw new ArriendoException("El vehículo no está vigente para arrendar.");
        if(c.getEdad() < v.getEdadMinima()) throw new ClienteException("El Cliente no posee la edad mínima.");
        if(c.getFechaVencLicencia().isBefore(termino)) throw new ClienteException("La licencia vence antes del fin del arriendo.");
        if(c.buscaArriendoVigente(inicio).isPresent()) throw new ClienteException("El cliente ya posee un arriendo vigente.");
        Arriendo a = new Arriendo(v,c,inicio,termino);
        v.addArriendo(a);
        c.addArriendo(a);
        return a.getCosto();
    }

    public String[] listaArriendosDeCliente(String rut) throws ArriendoException {
        Cliente c = buscaCliente(rut).orElseThrow(()-> new ArriendoException("No existe el cliente."));
        String[] out = new String[c.getArriendos().size()];
        if(out.length == 0) throw new ArriendoException("El cliente no tiene arriendos vigentes.");
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        for(int i=0;i< out.length;i++) {
            out[i] = c.getArriendos().get(i).getVehiculo().getPatente()+";"+c.getArriendos().get(i).getFechaInicio().format(dtf)+
                    ";"+c.getArriendos().get(i).getFechaTermino().format(dtf)+";"+c.getArriendos().get(i).getDuracion().getMonths()+
                    ";"+c.getArriendos().get(i).getDias()+";"+c.getArriendos().get(i).getCosto();
        }
        return out;
    }

    public String[] listaVehiculosDisponibles(LocalDate inicio, LocalDate termino) throws ArriendoException {
        if(!termino.isAfter(inicio)) throw new ArriendoException("La fecha de termino es después del inicio.");
        ArrayList<Vehiculo> vehiculosDiponibles = new ArrayList<>();
        for(Vehiculo v : vehiculos) {
            if(v.isDisponible(inicio,termino)) vehiculosDiponibles.add(v);
        }
        String[] out = new String[vehiculosDiponibles.size()];
        if(out.length == 0) return new String[0];

        for(int i = 0; i<out.length;i++) {
            Vehiculo v = vehiculosDiponibles.get(i);
            String tipo = v instanceof Auto ? "AUTO" : "CAMION";
            out[i] = v.getPatente()+";"+v.getMarca()+";"+tipo+";"+v.calculaCosto(inicio, termino);
        }
        return out;
    }

    public Optional<Vehiculo> buscaVehiculo(String patente) {
        for(Vehiculo v : vehiculos) {
            if(v.getPatente().equals(patente)) return Optional.of(v);
        }
        return Optional.empty();
    }

    public Optional<Cliente> buscaCliente(String rut) {
        for(Cliente c : clientes) {
            if(c.getRut().equals(rut)) return Optional.of(c);
        }
        return Optional.empty();
    }
}

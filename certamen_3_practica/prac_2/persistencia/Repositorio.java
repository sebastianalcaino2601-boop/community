package persistencia;
import modelo.Equipo;

public interface Repositorio {
   void guardar(Equipo[] equipos);
   Equipo[] cargar();
}

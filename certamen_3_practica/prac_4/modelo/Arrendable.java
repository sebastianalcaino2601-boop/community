package modelo;
import java.time.LocalDate;

public interface Arrendable {
    int calculaCosto(LocalDate inicio, LocalDate termino);
    int getEdadMinima();
}

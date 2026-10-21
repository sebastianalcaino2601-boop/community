package persistencia;
import java.io.*;
import modelo.*;
import java.util.*;
import java.time.LocalDate;

public class PersistenciaTaller {

    public ArrayList<Taller> cargar() throws FileNotFoundException{
        ArrayList<Taller> tallers = new ArrayList<>();
        File arch = new File("src/talleres.txt");
        if(!arch.exists()){
            return tallers;
        }
        try(Scanner s = new Scanner(arch)){
            while(s.hasNextLine()){
                String line = s.nextLine();
                String[] datos = line.split(";");

                String codigo = datos[0];
                String nombre = datos[1];
                LocalDate fecha = LocalDate.parse(datos[2]);
                int cupos = Integer.parseInt(datos[3]);

                tallers.add(new Taller(codigo,nombre,fecha,cupos));
            }
            s.close();
        }catch(FileNotFoundException e){
            return new ArrayList<>();
        }
        return tallers;
    }

    public void guardar(ArrayList<Taller> tallers) throws FileNotFoundException{
        PrintWriter out = new PrintWriter("src/talleres.txt");
        try{
            for(Taller t : tallers){
                out.println(t.toString());
            }
        }finally{
            out.close();
        }
    }

}

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class BusquedaBinaria {

    public List<Integer> leerDatos(String rutaArchivo) {
        List<Integer> numeros = new ArrayList<>();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea = reader.readLine();
            if (linea != null && !linea.isEmpty()) {
                String[] valores = linea.split(" ");
                for (String valor : valores) {
                    numeros.add(Integer.parseInt(valor.trim()));
                }
            }
        } catch (IOException e) {
            System.out.println("Error al cargar el archivo");
        } catch (NumberFormatException e) {
            System.out.println("Error, solo ingresar numeros");
        }
        
        return numeros;
    }

    public void imprimirLista(List<Integer> lista) {
        System.out.println(lista);
    }

    public int buscar(List<Integer> lista, int objetivo) {
        return -1; 
    }
}
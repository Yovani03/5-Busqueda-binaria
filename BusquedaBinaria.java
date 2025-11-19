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
            System.out.println("Error al leer archivo");
        } catch (NumberFormatException e) {
            System.out.println("Error dato no es numero");
        }
        
        return numeros;
    }
    // los datos de este metodo tienen que estar ordenados
    public void imprimirLista(List<Integer> lista) {
        System.out.println(lista);
    }

    public int buscar(List<Integer> lista, int objetivo) {
        int bajo = 0;
        int alto = lista.size() - 1;

        while (bajo <= alto) {
            int centro = bajo + (alto - bajo) / 2;
            int valorCentro = lista.get(centro);

            if (valorCentro == objetivo) {
                return centro; // Encontrado y devolver la posicion
            }
            // metodo de busqueda binaria
            if (valorCentro < objetivo) {
                bajo = centro + 1; // Buscar en la mitad derecha
            } else {
                alto = centro - 1; // Buscar en la mitad izquierda
            }
        }
        
        return -1; // No encontrado
    }
}
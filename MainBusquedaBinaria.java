import java.util.List;
import java.util.Scanner;

public class MainBusquedaBinaria {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("--- Busqueda Binaria ---");

        BusquedaBinaria buscador = new BusquedaBinaria();
        
        List<Integer> lista = buscador.leerDatos("C:\\TrabajosGabriela\\5 Busqueda Binaria\\resources\\datos.txt");
        
        System.out.println("Lista: " + lista);
        
        System.out.print("Que numero buscas?: ");
        int objetivo = scanner.nextInt();
        
        int resultado = buscador.buscar(lista, objetivo);
        
        if (resultado != -1) {
            System.out.println("Encontrado en la posicion: " + resultado);
        } else {
            System.out.println("El numero no esta en la lista");
        }
    }
}
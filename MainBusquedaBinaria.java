import java.util.List;
import java.util.Scanner;

public class MainBusquedaBinaria {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Busqueda Binaria");

        BusquedaBinaria buscador = new BusquedaBinaria();
        
        
        String entrada = "C:\\TrabajosGabriela\\5 Busqueda Binaria\\resources\\datos.txt";
        String carpetaSalida = "C:\\TrabajosGabriela\\5 Busqueda Binaria\\resultados";
        
        
        List<Integer> lista = buscador.leerDatos(entrada);
        System.out.println("Lista: " + lista);
        
        System.out.print("Que numero buscas?: ");
        int objetivo = scanner.nextInt();
        scanner.nextLine(); 
        
        System.out.print("Nombre archivo salida: ");
        String nombreSalida = scanner.nextLine();
        
        int resultado = buscador.buscar(lista, objetivo);
        String mensajeFinal;
        
        if (resultado != -1) {
            mensajeFinal = "El numero solicitado esta en la posision " + resultado;
            System.out.println("Encontrado: " + resultado);
        } else {
            mensajeFinal = "El numero no fue encontrado en la lista.";
            System.out.println("No encontrado.");
        }
        
        buscador.escribirResultado(carpetaSalida + "\\" + nombreSalida, mensajeFinal);
        System.out.println("Resultado guardado.");
    }
}
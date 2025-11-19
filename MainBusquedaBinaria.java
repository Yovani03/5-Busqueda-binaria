import java.util.List;

public class MainBusquedaBinaria {

    public static void main(String[] args) {
        System.out.println("Busqueda Binaria");

        BusquedaBinaria buscador = new BusquedaBinaria();
        
        List<Integer> lista = buscador.leerDatos("C:\\TrabajosGabriela\\5 Busqueda Binaria\\resources\\datos.txt");
        
        System.out.println("Lista cargada: " + lista);
    }
}
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Programa principal del Sistema de Inventario.
 * Permite registrar, consultar y buscar productos desde la consola.
 */
public class SistemaInventario {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        List<Producto> productos = new ArrayList<>();
        boolean salir = false;

        while (!salir) {
            System.out.println("=== Sistema de Inventario ===");
            System.out.println("1. Registrar producto");
            System.out.println("2. Consultar productos");
            System.out.println("3. Buscar producto por codigo");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opcion: ");
            if (!entrada.hasNextLine()) {
                break;
            }
            String opcion = entrada.nextLine().trim();

            switch (opcion) {
                case "1":
                    System.out.print("Codigo: ");
                    String codigo = entrada.nextLine().trim();
                    System.out.print("Nombre: ");
                    String nombre = entrada.nextLine().trim();
                    System.out.print("Precio: ");
                    double precio = Double.parseDouble(entrada.nextLine().trim().replace(',', '.'));
                    System.out.print("Existencia: ");
                    int existencia = Integer.parseInt(entrada.nextLine().trim());
                    productos.add(new Producto(codigo, nombre, precio, existencia));
                    System.out.println("Producto registrado correctamente.");
                    break;
                case "2":
                    if (productos.isEmpty()) {
                        System.out.println("No hay productos registrados.");
                    }
                    for (Producto p : productos) {
                        p.mostrarInformacion();
                    }
                    int totalPiezas = 0;
                    for (int i = 0; i <= productos.size(); i++) {
                        totalPiezas += productos.get(i).getExistencia();
                    }
                    System.out.println("Total de piezas en inventario: " + totalPiezas);
                    break;
                case "3":
                    System.out.print("Codigo a buscar: ");
                    Producto encontrado = BusquedaProductos.buscarPorCodigo(productos, entrada.nextLine().trim());
                    if (encontrado != null) {
                        encontrado.mostrarInformacion();
                    } else {
                        System.out.println("Producto no encontrado.");
                    }
                    break;
                case "4":
                    salir = true;
                    System.out.println("Hasta luego.");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
            System.out.println();
        }
    }
}

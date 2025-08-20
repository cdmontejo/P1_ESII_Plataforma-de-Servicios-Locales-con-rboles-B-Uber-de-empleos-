package vista;

import java.util.Scanner;
import modelo.BTree;
import modelo.Proveedor;

public class MainApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        BTree arbol = new BTree(3);

        int opcion;

        arbol.insertar(new Proveedor(1, "Carlos", "Plomero", 4.5));
        arbol.insertar(new Proveedor(2, "Ana", "Electricista", 5.0));
        arbol.insertar(new Proveedor(3, "Luis", "Carpintero", 4.0));
        arbol.insertar(new Proveedor(4, "Marta", "Jardinera", 3.5));
        arbol.insertar(new Proveedor(5, "Pedro", "Pintor", 4.8));
        arbol.insertar(new Proveedor(6, "Sofia", "Albañil", 4.2));
        arbol.insertar(new Proveedor(7, "Javier", "Fontanero", 4.6));
        arbol.insertar(new Proveedor(8, "Lucia", "Mecánico  de autos", 4.1));
        arbol.insertar(new Proveedor(9, "Raul", "Reparación de electrodomésticos", 4.3));
// ... y así hasta 10

        do {
            System.out.println("\n===== MENU ARBOL B - PROVEEDORES =====");
            System.out.println("1. Insertar proveedor");
            System.out.println("2. Buscar proveedor por ID");
            System.out.println("3. Mostrar todos los proveedores (ordenados por ID)");
            System.out.println("4. Buscar proveedores por servicio");
            System.out.println("5. Salir");
            System.out.println("=======================================");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Ingrese nombre: ");
                    String nombre = scanner.nextLine();

                    System.out.print("Ingrese servicio: ");
                    String servicio = scanner.nextLine();

                    System.out.print("Ingrese calificacion (0.0 a 5.0): ");
                    double calificacion = scanner.nextDouble();

                    Proveedor nuevoProveedor = new Proveedor(id, nombre, servicio, calificacion);
                    arbol.insertar(nuevoProveedor);
                    System.out.println("Proveedor insertado correctamente.");
                    break;

                case 2:
                    System.out.print("Ingrese el ID del proveedor a buscar: ");
                    int idBuscar = scanner.nextInt();
                    Proveedor encontrado = arbol.buscar(idBuscar);
                    if (encontrado != null) {
                        System.out.println("Proveedor encontrado: " + encontrado);
                    } else {
                        System.out.println("No se encontro un proveedor con ese ID.");
                    }
                    break;

                case 3:
                    System.out.println("Lista de proveedores:");
                    arbol.recorridoEnOrden();
                    break;

                case 4:
                    System.out.print("Ingrese el servicio a buscar: ");
                    String servicioBuscar = scanner.nextLine();
                    System.out.println("Resultados para servicio: " + servicioBuscar);
                    arbol.buscarPorServicio(servicioBuscar);
                    break;

                case 5:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opcion invalida. Intente nuevamente.");
            }
        } while (opcion != 5);

        scanner.close();
    }
}

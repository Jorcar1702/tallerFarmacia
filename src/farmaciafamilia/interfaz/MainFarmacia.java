package farmaciafamilia.interfaz;

import farmaciafamilia.negocio.Farmacia;
import farmaciafamilia.modelo.MedicamentoPerecedero;
import farmaciafamilia.modelo.ProductoNoPerecedero;

import java.time.LocalDate;
import java.util.Scanner;

public class MainFarmacia {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Farmacia farmacia = new Farmacia("Farmacia Familiar", "Zambiza");

        int op;
        do {
            menu();
            op = Integer.parseInt(sc.nextLine());
            switch (op) {
                case 1: {
                    System.out.print("Ingrese ID: ");
                    String id = sc.nextLine();
                    System.out.print("Ingrese nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Ingrese stock: ");
                    int stock = Integer.parseInt(sc.nextLine());
                    System.out.print("Ingrese precio: ");
                    double precio = Double.parseDouble(sc.nextLine());
                    System.out.print("Ingrese fecha caducidad (YYYY-MM-DD): ");
                    LocalDate fecha = LocalDate.parse(sc.nextLine());
                    System.out.print("Ingrese lote: ");
                    String lote = sc.nextLine();

                    MedicamentoPerecedero med = new MedicamentoPerecedero(id, nombre, stock, precio, fecha, lote);
                    farmacia.getInventario().registrarProducto(med);
                    System.out.println("Medicamento perecedero registrado.");
                } break;

                case 2: {
                    System.out.print("Ingrese ID: ");
                    String id = sc.nextLine();
                    System.out.print("Ingrese nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Ingrese stock: ");
                    int stock = Integer.parseInt(sc.nextLine());
                    System.out.print("Ingrese precio: ");
                    double precio = Double.parseDouble(sc.nextLine());
                    System.out.print("Ingrese categoría insumo: ");
                    String categoria = sc.nextLine();

                    ProductoNoPerecedero prod = new ProductoNoPerecedero(id, nombre, stock, precio, categoria);
                    farmacia.getInventario().registrarProducto(prod);
                    System.out.println("Producto no perecedero registrado.");
                } break;

                case 3: {
                    farmacia.mostrarInventario();
                } break;

                case 4: {
                    System.out.print("Ingrese ID producto: ");
                    String id = sc.nextLine();
                    System.out.print("Ingrese cantidad: ");
                    int cantidad = Integer.parseInt(sc.nextLine());
                    farmacia.venderProducto(id, cantidad);
                } break;

                case 5: {
                    System.out.print("Ingrese nombre producto: ");
                    String nombre = sc.nextLine();
                    var encontrado = farmacia.getInventario().buscarProducto(nombre);
                    if (encontrado != null) {
                        System.out.println("Encontrado: " + encontrado.getNombre() +
                                " - Stock: " + encontrado.getStockActual());
                    } else {
                        System.out.println("Producto no encontrado.");
                    }
                } break;
                case 6:
                    System.out.print("Ingrese ID del producto: ");
                    String idStock = sc.nextLine();
                    System.out.print("Ingrese cantidad a agregar: ");
                    int cantidadStock = Integer.parseInt(sc.nextLine());
                    farmacia.getInventario().aumentarStock(idStock, cantidadStock);
                    break;

                case 7: {
                    System.out.println("Saliendo del sistema...");
                } break;

                default:
                    System.out.println("Opción inválida.");
            }
        } while (op != 7);

        sc.close();
    }

    public static void menu() {
        System.out.println("\n*********** Farmacia Familiar **********");
        System.out.println("1. Registrar medicamento perecedero");
        System.out.println("2. Registrar producto no perecedero");
        System.out.println("3. Mostrar inventario");
        System.out.println("4. Vender producto");
        System.out.println("5. Buscar producto");
        System.out.println("6.Agregar Stock");
        System.out.println("7. Salir");
        System.out.print("Ingrese una opción: ");
    }
}


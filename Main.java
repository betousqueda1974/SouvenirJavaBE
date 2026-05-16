
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);
    ProductoService servicio = new ProductoService();
    int opcion = -1;


        //Para poder tener datos de prueba. Cargar algunos productos hardcodeados
        servicio.agregar("Producto1", 22, 2);
        servicio.agregar("Producto2", 44, 4);
        servicio.agregar("Producto3", 66, 6);
        servicio.agregar("Producto4", 88, 8);



    System.out.println("=== Gestión de Productos ===");

    while (opcion != 0) {
      System.out.println("\nSelecciona una opción");
      System.out.println("1. Agregar producto");
      System.out.println("2. Listar productos");
      System.out.println("3. Buscar por ID");
      System.out.println("4. Buscar por Nombre");
      System.out.println("5. Actualizar Producto");
      System.out.println("6. Eliminar por ID");
      System.out.println("7. Crear Pedido");
      System.out.println("8. Listar Pedido");
      System.out.println("0. Salir");
      System.out.print("Opción: ");

      // Validamos que ingrese un número
      if (!sc.hasNextInt()) {
        System.out.println("Ingresá un número válido.");
        sc.next(); // descartamos el input inválido
        continue;
      }

      opcion = sc.nextInt();
      sc.nextLine(); // limpiamos el buffer

      if (opcion == 1) {
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        while (nombre.isBlank()) {
          System.out.println("El nombre no puede estar vacío.");
          System.out.print("Nombre: ");
          nombre = sc.nextLine();
          continue;
        }

        System.out.print("Precio: ");
        while (!sc.hasNextDouble()) {
          System.out.println("El precio debe ser un número.");
          sc.next();
          System.out.print("Precio: ");
        }
        
        double precio = sc.nextDouble();
        while (precio <= 0) {
          System.out.println("El precio debe ser mayor a cero.");
          System.out.print("Precio: ");
          precio = sc.nextDouble();
        }

        System.out.print("Stock: ");
        while (!sc.hasNextInt()) {
          System.out.println("El stock debe ser un número entero.");
          sc.next();
          System.out.print("Stock: ");
        }

        int stock = sc.nextInt();
        sc.nextLine();

        while (stock < 0) {
          System.out.println("El stock no puede ser negativo.");
          System.out.print("Stock: ");
          stock = sc.nextInt();
        }

        servicio.agregar(nombre, precio, stock);

      } else if (opcion == 2) {
        servicio.listar();

      } else if (opcion == 3) {
        System.out.print("ID a buscar: ");
        while (!sc.hasNextInt()) {
          System.out.print("Ingresá un ID válido: ");
          sc.next();
          continue;
        }
        
        int id = sc.nextInt();
        sc.nextLine();

        try {
          Producto p = servicio.buscarPorId(id);
          System.out.println("Encontrado: " + p);
        } catch (ProductoNoEncontrado e) {
          System.out.println(e.getMessage());
        }

      } else if (opcion == 4) {
        System.out.print("Nombre a buscar: ");
        String nombre = sc.nextLine();
        
        try {
          Producto p = servicio.buscarPorNombre(nombre);
          System.out.println("Encontrado: " + p);
        } catch (ProductoNoEncontradoNombre  e) {
          System.out.println(e.getMessage());
        }

      } else if (opcion == 5) {
        System.out.print("ID de Producto a modificar: ");
        while (!sc.hasNextInt()) {
          System.out.print("Ingresá un ID válido: ");
          sc.next();
          continue;
        }
        
        int id = sc.nextInt();
        sc.nextLine();

        try {
          Producto p = servicio.buscarPorId(id);
          System.out.println("Encontrado: " + p);
        
          System.out.print("Ingrese nuevo nombre: ");
          String nombre = sc.nextLine();

          while (nombre.isBlank()) {
            System.out.println("El nombre no puede estar vacío.");
            System.out.print("Ingrese nuevo nombre: ");
            nombre = sc.nextLine();
            continue;
          }

          System.out.print("Ingrese nuevo precio: ");
          while (!sc.hasNextDouble()) {
            System.out.println("El precio debe ser un número.");
            sc.next();
            System.out.print("Ingrese nuevo precio: ");
          }
          
          double precio = sc.nextDouble();
          while (precio <= 0) {
            System.out.println("El precio debe ser mayor a cero.");
            System.out.print("Ingrese nuevo precio: ");
            precio = sc.nextDouble();
          }

          System.out.print("Ingrese nuevo stock: ");
          while (!sc.hasNextInt()) {
            System.out.println("El stock debe ser un número entero.");
            sc.next();
            System.out.print("Ingrese nuevo stock: ");
          }

          int stock = sc.nextInt();
          sc.nextLine();

          while (stock < 0) {
            System.out.println("El stock no puede ser negativo.");
            System.out.print("Ingrese nuevo stock: ");
            stock = sc.nextInt();
          }

          servicio.modificar(id, nombre, precio, stock);
        
        } catch (ProductoNoEncontrado e) {
          System.out.println(e.getMessage());
        }

      } else if (opcion == 6) {
        System.out.print("ID a eliminar: ");
        while (!sc.hasNextInt()) {
          System.out.print("Ingresá un ID válido: ");
          sc.next();
          continue;
        }

        int id = sc.nextInt();
        sc.nextLine();

        try {
          servicio.eliminar(id);
        } catch (ProductoNoEncontrado e) {
          System.out.println(e.getMessage());
        }

      } else if (opcion == 7) {
        System.out.println("Función no Implementada");

      } else if (opcion == 8) {
        System.out.println("Función no Implementada");

      } else if (opcion != 0) {
        System.out.println("Opción no válida. Elegí entre 0 y 7.");
      }
    }

    System.out.println("Ud. ha salido de la aplicación");
    sc.close();
  }
}
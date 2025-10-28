import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Crear producto electrónico
        ProductoElectronico electronico = null;
        while (electronico == null) {
            try {
                System.out.println("=== Crear Producto Electrónico ===");
                System.out.print("Nombre: ");
                String nombreE = sc.nextLine();
                System.out.print("Precio: ");
                double precioE = Double.parseDouble(sc.nextLine());
                System.out.print("Código: ");
                String codigoE = sc.nextLine();
                System.out.print("Meses de garantía: ");
                int garantia = Integer.parseInt(sc.nextLine());

                electronico = new ProductoElectronico(nombreE, precioE, codigoE, garantia);
                System.out.println("Producto creado: " + electronico.getDetalleBase());

            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage() + " Intenta de nuevo.\n");
            }
        }

        // Crear producto alimenticio
        ProductoAlimenticio alimento = null;
        while (alimento == null) {
            try {
                System.out.println("\n=== Crear Producto Alimenticio ===");
                System.out.print("Nombre: ");
                String nombreA = sc.nextLine();
                System.out.print("Precio: ");
                double precioA = Double.parseDouble(sc.nextLine());
                System.out.print("Código: ");
                String codigoA = sc.nextLine();
                System.out.print("Fecha de caducidad (YYYY-MM-DD): ");
                String fecha = sc.nextLine();

                alimento = new ProductoAlimenticio(nombreA, precioA, codigoA, fecha);
                System.out.println("Producto creado: " + alimento.getDetalleBase());

            } catch (IllegalArgumentException | InventarioException e) {
                System.out.println("Error: " + e.getMessage() + " Intenta de nuevo.\n");
            }
        }

        System.out.println("\nTotal de productos creados: " + Producto.getContadorProductos());
        sc.close();
    }
}
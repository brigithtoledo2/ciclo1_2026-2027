import java.util.Scanner;

public class Ventas {
    public static void main(String[] args) {
        String FIN_VENTA = "fin";
        String codigo_venta = "", nombre_cliente = "", nombre_producto = "";
        int cantidad_uni = 0, ventas_procesadas = 0;
        float precio_uni = 0.0f, total_venta = 0.0f, total_ventasdia = 0.0f;
        Scanner sc = new Scanner(System.in);

        System.out.println("\nIngrese el código de la venta (ingrese fin para finalizar): ");
        codigo_venta = sc.nextLine();

        while (!codigo_venta.equals(FIN_VENTA)) {
            System.out.println("Ingrese el nombre del cliente : ");
            nombre_cliente = sc.nextLine();
            System.out.println("Ingrese el nombre del producto vendido: ");
            nombre_producto = sc.nextLine();
            System.out.println("Ingrese la cantidad unitaria: ");
            cantidad_uni = sc.nextInt();
            System.out.println("Ingrese el precio unitario: ");
            precio_uni = sc.nextFloat();
            sc.nextLine();

            total_venta = cantidad_uni * precio_uni;
            total_ventasdia = total_ventasdia + total_venta;
            ventas_procesadas = ventas_procesadas + 1;
            System.out.println("\nEl total de la venta es: $" + total_venta);

            System.out.println("\nIngrese el código de la venta (ingrese fin para finalizar): ");
            codigo_venta = sc.nextLine();
        }
        System.out.println("Ventas del día: ");
        System.out.println("Código: " + codigo_venta);
        System.out.println("Cliente: " + nombre_cliente);
        System.out.println("Producto: " + nombre_producto);
        System.out.println("Cantidad: " + cantidad_uni);
        System.out.println("Precio unitario: " + precio_uni);
        System.out.println("TOTAL: " + total_ventasdia);
        System.out.println("Ventas procesadas: " + ventas_procesadas);
        sc.close();
    }
}
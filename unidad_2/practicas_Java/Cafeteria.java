import java.util.Scanner;

public class Cafeteria {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float PRECIO_CAFE = 1.50f;
        float PRECIO_SANDWICH = 2.50f;
        float PRECIO_JUGO = 2.00f;
        int numClientes = 0, tipo = 0, cantidad = 0;
        float precio = 0, valorPagar = 0, totalRecaudado = 0;
        String nombre = "";

        do {
            System.out.print("Cantidad de clientes a atender: ");
            numClientes = sc.nextInt();
            if (numClientes <= 0) {
                System.out.println("Error: ingrese un número mayor a 0.");
            }

        } while (numClientes <= 0);
        sc.nextLine();

        for (int i = 1; i <= numClientes; i++) {
            System.out.println("\nCliente " + i);
            System.out.print("Nombre: ");
            nombre = sc.nextLine();

            do {
                System.out.print("\nTipo de producto: \n1. Café\n2. Sándwich\n3. Jugo natural\nSeleccione una opción: ");
                tipo = sc.nextInt();
                if (tipo < 1 || tipo > 3) {
                    System.out.println("Error: producto inválido. Intente nuevamente.");
                }
            } while (tipo < 1 || tipo > 3);

            do {
                System.out.print("Cantidad de productos: ");
                cantidad = sc.nextInt();
                if (cantidad <= 0) {
                    System.out.println("Error: la cantidad debe ser mayor a 0.");
                }
            } while (cantidad <= 0);
            sc.nextLine();

            switch (tipo) {
                case 1:
                    precio = PRECIO_CAFE;
                    break;
                case 2:
                    precio = PRECIO_SANDWICH;
                    break;
                case 3:
                    precio = PRECIO_JUGO;
                    break;
            }
            valorPagar = precio * cantidad;
            totalRecaudado = totalRecaudado + valorPagar;

            System.out.println("\nNombre: " + nombre);
            System.out.println("Valor a pagar: " + valorPagar);
        }

        System.out.println("\nTotal recaudado: " + totalRecaudado);
        sc.close();
    }
}
import java.util.Scanner;

public class Compras {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float DESCUENTO = 0.05f;
        float precio = 0.0f, total = 0.0f, descuento = 0.0f;
        
        while (true) {
            System.out.println("Ingrese el precio del producto:");
            precio = sc.nextInt();

            total = total + precio;
             
            if (total > 100) {
                descuento = total * DESCUENTO;
                total = total - descuento;
            }
            System.out.println("El total a pagar es:" + total);

            if (precio == 0) {
                break;
            }
        }
            sc.close();
        }
    }
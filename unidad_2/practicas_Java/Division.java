import java.util.Scanner;

public class Division {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int dividendo = 0, divisor = 0, cont = 0;

        System.out.println("Ingrese el dividendo:");
        dividendo = sc.nextInt();
        System.out.println("Ingrese el divisor:");
        divisor = sc.nextInt();

        while (dividendo >= divisor && divisor > 0) {
            dividendo = dividendo - divisor;
            cont++;
        }

        if (cont > 0) {
            System.out.println("El resultado es---> " + cont + " y el residuo es---> " + dividendo);
        } else {
            System.out.println("No se puede dividir para 0.");
        }
        sc.close();
    }
}

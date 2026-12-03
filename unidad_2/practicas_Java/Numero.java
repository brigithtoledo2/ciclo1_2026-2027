import java.util.Scanner;

public class Numero {

    public static void main(String[] argd) {
        Scanner sc = new Scanner(System.in);
        int n = 1, suma = 0;

        do {
            System.out.println("Ingrese un número (0 para salir):");
            n = sc.nextInt();


        for (int i = 1; i < n; i++) {
            if (n % i == 0) {
                suma = suma + i;
            }
        }

        if (suma == n) {
            System.out.println("El número es perfecto.");
        } else {
            System.out.println("El número no es perfecto.");
        }
        } while (n != 0);
        sc.close();
    }

}

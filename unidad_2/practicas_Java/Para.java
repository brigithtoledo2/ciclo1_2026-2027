import java.util.Scanner;

public class Para {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 1, factorial = 1;

        System.out.println("Ingrese el numero: ");
        n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            factorial = factorial * i;
        } 
        System.out.println("El factorial es: " + factorial);
        sc.close();
    }
}

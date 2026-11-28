import java.util.Scanner;

public class Fibo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int MAX = 39;
        int n = 0; 
        int i = 1, temp = 0, fib_a = 1, fib_b = 1, signo = 1;
        float factorial = 1.0f;
        String fac = "";

        do {
            System.out.println("Ingrese un numero: ");
            n = sc.nextInt();
        } while (n < 1 || n > MAX);

        do {
            if (i > 1) {
                factorial = factorial * (i - 1) * i;
            }

            if (i == 1) {
                fac = fac + i + "!/" + fib_a; 
            } else if (signo == 1) {
                fac = fac + " + " + i + "!/" + fib_a;
            } else {
                fac = fac + " - " + i + "!/" + fib_a;
            }
            signo = -signo;

            temp = fib_a + fib_b;
            fib_a = fib_b;
            fib_b = temp;

            i = i + 2;
        } while (i <= n);

        System.out.println("S = " + fac);

        sc.close();
    }
}
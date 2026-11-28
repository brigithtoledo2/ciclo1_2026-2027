import java.util.Scanner;

public class Contraseña {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int INTENTOS = 3;
        int cont = 0;
        String contraseña = "";
        String contraseña_correcta = "1111";

        for (int i = 1; i <= INTENTOS; i++) {
            System.out.println("Ingrese la contraseña:");
            contraseña = sc.next();

            if (contraseña.equals(contraseña_correcta)) {
                System.out.println("Acceso concedido.");
                break;
            } else {
                System.out.println("Acceso denegado.");
            }
            
            cont++;
            System.out.println("Intento: " + cont);
        }
        sc.close();
    }
}
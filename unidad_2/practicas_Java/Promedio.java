import java.util.Scanner;

public class Promedio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = 1, contador = 0, edad = 0;
        float promedio = 0.0f;

        while (opcion == 1) {
            System.out.println("Ingresar la edad");
            edad = edad + sc.nextInt();
            contador++;

            System.out.println("Presione 1 para agregar otra edad");
            opcion = sc.nextInt();
        }
        promedio = (float)edad / (float)contador;
        System.out.println("El promedio de edades es: " + promedio);

        sc.close();
    }
}

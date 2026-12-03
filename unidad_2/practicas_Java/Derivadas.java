import java.util.Scanner;

// Regla constante, potencia, suma, resta, producto y cociente
public class Derivadas {

    public int[] separar(String cadena) {
        int a = 1;
        int n = 0;

        cadena = cadena.replaceAll(" ", "");
        int indiceX = cadena.indexOf('x');

        if (indiceX == -1) {
            a = Integer.parseInt(cadena);
            return new int[] { a, n };
        }
        n = 1;

         if (indiceX > 0) {
            String coef = cadena.substring(0, indiceX);
            if (coef.equals("-")) {
                a = -1;
            } else if (coef.equals("+")) {
                a = 1;
            } else {
                a = Integer.parseInt(coef);
            }
        }

        int indicePotencia = cadena.indexOf('^');
        if (indicePotencia >= 0) {
            n = Integer.parseInt(cadena.substring(indicePotencia + 1));
        }

        return new int[] { a, n };
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\nMenú para resolver derivadas\nElija qué operación quiere realizar");
            System.out.println("Opción 1: Constante");
            System.out.println("Opción 2: Potencia");
            System.out.println("Opción 3: Constante por función");
            System.out.println("Opción 4: Suma");
            System.out.println("Opción 5: Resta");
            System.out.println("Opción 6: Producto");
            System.out.println("Opción 7: Cociente");
            System.out.println("Opción 0: Salir");
            opcion = Integer.parseInt(sc.nextLine());

            if (opcion == 0) {
                break;
            }

            int a = 0, n = 0, b = 0, m = 0;
            String cadena = "", cadena2 = "";
            int[] separacion;

            switch (opcion) {
                case 1:
                    System.out.println("Ingrese la constante: ");
                    cadena = sc.nextLine();
                    separacion = new Derivadas().separar(cadena);
                    n = separacion[1];
                    if (n != 0) {
                        System.out.println("Eso no es una constante.");
                    } else {
                        System.out.println("Solución: f'(x) = 0");
                    }
                    break;
                case 2:
                    System.out.println("Ingrese la función f(x): ");
                    cadena = sc.nextLine();
                    separacion = new Derivadas().separar(cadena);
                    a = separacion[0];
                    n = separacion[1];
                    System.out.println("Solución: f'(x) = " + (a * n) + "x^" + (n - 1));
                    break;
                case 3:
                    System.out.println("Ingrese la constante: ");
                    cadena = sc.nextLine();
                    separacion = new Derivadas().separar(cadena);
                    a = separacion[0];
                    n = separacion[1];

                    System.out.println("Ingrese la función f(x): ");
                    cadena2 = sc.nextLine();
                    separacion = new Derivadas().separar(cadena2);
                    b = separacion[0];
                    m = separacion[1];
                     if (n != 0) {
                        System.out.println("El primer dato debe ser una constante.");
                    } else {
                        System.out.println("Solución: f'(x) = " + (a * b * m) + "x^" + (m - 1));
                    }
                    break;
                case 4:
                    System.out.println("Ingrese la función f(x): ");
                    cadena = sc.nextLine();
                    separacion = new Derivadas().separar(cadena);
                    a = separacion[0];
                    n = separacion[1];

                    System.out.println("Ingrese la función g(x): ");
                    cadena2 = sc.nextLine();
                    separacion = new Derivadas().separar(cadena2);
                    b = separacion[0];
                    m = separacion[1];
                    System.out.println("Solución: f'(x) = " + (a * n) + "x^" + (n - 1) + " + (" + (b * m) + "x^" + (m - 1) + ")");
                    break;
                case 5:
                    System.out.println("Ingrese la función f(x): ");
                    cadena = sc.nextLine();
                    separacion = new Derivadas().separar(cadena);
                    a = separacion[0];
                    n = separacion[1];

                    System.out.println("Ingrese la función g(x): ");
                    cadena2 = sc.nextLine();
                    separacion = new Derivadas().separar(cadena2);
                    b = separacion[0];
                    m = separacion[1];
                    System.out.println("Solución: f'(x) = " + (a * n) + "x^" + (n - 1) + " - (" + (b * m) + "x^" + (m - 1) + ")");
                    break;
                case 6:
                    System.out.println("Ingrese la función f(x): ");
                    cadena = sc.nextLine();
                    separacion = new Derivadas().separar(cadena);
                    a = separacion[0];
                    n = separacion[1];

                    System.out.println("Ingrese la función g(x): ");
                    cadena2 = sc.nextLine();
                    separacion = new Derivadas().separar(cadena2);
                    b = separacion[0];
                    m = separacion[1];
                    System.out.println("Solución: f'(x) = " + (a * b * (n + m)) + "x^" + (n + m - 1));
                    break;
                case 7:
                    System.out.println("Ingrese la función f(x): ");
                    cadena = sc.nextLine();
                    separacion = new Derivadas().separar(cadena);
                    a = separacion[0];
                    n = separacion[1];
                    
                    System.out.println("Ingrese la función g(x): ");
                    cadena2 = sc.nextLine();
                    separacion = new Derivadas().separar(cadena2);
                    b = separacion[0];
                    m = separacion[1];
                    if (b == 0) {
                    System.out.println("El denominador no puede ser 0.");
                    } else {
                    System.out.println("Solución: f'(x) = (" + (a * b * (n - m)) + "x^" + (n + m - 1)
                    + ") / (" + (b * b) + "x^" + (2 * m) + ")");
                }
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
        sc.close();
    }
}

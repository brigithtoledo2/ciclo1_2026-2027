import java.util.Scanner;

public class Ejercicio422 {
    public static void main(String[] args) {
        int REGISTROS = 5;
        int MIN = 100;
        int MAX = 5000;
        int BAJO = 500;
        int MEDIO = 1500;
        int ALTO = 3500;
        int vendedores = 0, categoria = 0;
        Scanner sc = new Scanner(System.in);

        while (vendedores < 1) {
            System.out.println("Ingrese la cantidad de vendedores: ");
            vendedores = sc.nextInt();
            
            if (vendedores < 1) {
                System.out.println("Cantidad inválida. Debe ser al menos 1 vendedor.");
            }
        }

        for (int v = 1; v <= vendedores; v++) {
            System.out.println(" \nVendedor " + v + ": ");

            int venta = 0, validos = 0, rechazados = 0, total = 0;
            float mayor = MIN, menor = MAX;
            float suma = 0.0f, promedio = 0.0f;


            for (int r = 1; r <= REGISTROS; r = r + 1) {
                
                do {
                    System.out.println("Ingrese el total vendido del registro " + r + " (en dólares): ");
                    venta = sc.nextInt();
                    
                    if (venta < MIN ||venta > MAX) {
                        rechazados++;
                        System.out.println("Venta inválida. Deben estar entre " + MIN + " y " + MAX + ".");
                    }
                
                } while (venta < MIN || venta > MAX);
                validos++;
                suma = suma + venta;
                
                if (venta < menor) {
                    menor = venta;
                } else if (venta > mayor) {
                    mayor = venta;
                }

                if (venta == MAX) {
                    System.out.println("Venta máxima permitida. ");
                }
                    
                if (venta < BAJO) {
                    categoria = 1;
                } else if (venta <= MEDIO) {
                    categoria = 2;
                } else if (venta >= ALTO) {
                    categoria = 4;
                } else {
                    categoria = 3;
                }

                switch (categoria) {
                case 1:
                    System.out.println("Nivel de venta bajo. \n");
                    break;
                case 2:
                    System.out.println("Nivel de venta medio. \n");
                    break;
                case 3:
                    System.out.println("Nivel de venta alto. \n");
                    break;
                case 4:
                    System.out.println("Nivel de venta muy alto. \n");
                    break;
                }
            } 
            promedio = suma / validos;
            total = validos + rechazados;

            System.out.println("INFORME DE VENTAS");
            System.out.println("Total procesado: " + total);
            System.out.println("Cantidad de registros válidos: " + validos);
            System.out.println("Cantidad de registros rechazados: " + rechazados);
            System.out.println("Promedio de ventas: " + promedio);
            System.out.println("Mayor valor: " + mayor);
            System.out.println("Menor valor: " + menor);   

            if (promedio >= MEDIO) {
            System.out.println("Clasificación final: Rendimiento comercial favorable.");
            } else {
                System.out.println("Clasificación final: Rendimiento comercial por debajo del presupuesto.");
            }
        }    
        sc.close();   
    }
}

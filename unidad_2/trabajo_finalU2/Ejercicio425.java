import java.util.Scanner;

public class Ejercicio425 {
    public static void main(String[] args) {
        int REGISTROS = 5;
        int MIN = 10;
        int MAX = 2000;
        int DEFICIENTE= 200;
        int REGULAR = 1000;
        int EXCELENTE = 1800;
        int operarios = 0, categoria = 0;
        Scanner sc = new Scanner(System.in);

        while (operarios < 1) {
            System.out.println("Ingrese la cantidad de operarios: ");
            operarios = sc.nextInt();
            
            if (operarios < 1) {
                System.out.println("Cantidad inválida. Debe ser al menos 1 operario.");
            }
        }

        for (int o = 1; o <= operarios; o++) {
            System.out.println(" \nOperario " + o + ": ");

            int produccion = 0,validos = 0, rechazados = 0, total = 0;
            float mayor = MIN, menor = MAX;
            float suma = 0.0f, promedio = 0.0f;


            for (int r = 1; r <= REGISTROS; r = r + 1) {
                
                do {
                    System.out.println("Ingrese la producción del registro " + r + " (en unidades): ");
                    produccion = sc.nextInt();
                    
                    if (produccion < MIN || produccion > MAX) {
                        rechazados++;
                        System.out.println("Producción inválida. Deben estar entre " + MIN + " y " + MAX + ".");
                    }
                
                } while (produccion < MIN || produccion > MAX);
                validos++;
                suma = suma + produccion;
                
                if (produccion < menor) {
                    menor = produccion;
                } else if (produccion > mayor) {
                    mayor = produccion;
                }

                if (produccion == MIN) {
                    System.out.println("Producción mínima permitida. ");
                }
                    
                if (produccion < DEFICIENTE) {
                    categoria = 1;
                } else if (produccion <= REGULAR) {
                    categoria = 2;
                } else if (produccion >= EXCELENTE) {
                    categoria = 4;
                } else {
                    categoria = 3;
                }

                switch (categoria) {
                case 1:
                    System.out.println("Nivel de producción deficiente. \n");
                    break;
                case 2:
                    System.out.println("Nivel de producción regular. \n");
                    break;
                case 3:
                    System.out.println("Nivel de producción alto. \n");
                    break;
                case 4:
                    System.out.println("Nivel de producción excelente. \n");
                    break;
                }
            } 
            promedio = suma / validos;
            total = validos + rechazados;

            System.out.println("INFORME DEL OPERARIO");
            System.out.println("Total procesado: " + total);
            System.out.println("Cantidad de registros válidos: " + validos);
            System.out.println("Cantidad de registros rechazados: " + rechazados);
            System.out.println("Promedio de saldos: " + promedio);
            System.out.println("Mayor valor: " + mayor);
            System.out.println("Menor valor: " + menor);   

            if (promedio >= REGULAR) {
            System.out.println("Clasificación final: Producción dentro del presupuesto.");
            } else {
                System.out.println("Clasificación final: Producción por debajo del presupuesto.");
            }
        }    
        sc.close();   
    }
}
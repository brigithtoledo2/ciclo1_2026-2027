import java.util.Scanner;

public class Ejercicio426 {
    public static void main(String[] args) {
        int REGISTROS = 5;
        int MIN = 1;
        int MAX = 500;
        int CORTA = 50;
        int MEDIA = 200;
        int MUY_LARGA = 450;
        int conductores = 0, categoria = 0;
        Scanner sc = new Scanner(System.in);

        while (conductores < 1) {
            System.out.println("Ingrese la cantidad de conductores: ");
            conductores = sc.nextInt();
            
            if (conductores < 1) {
                System.out.println("Error: Debe ser al menos 1 conductor.");
            }
        }

        for (int c = 1; c <= conductores; c++) {
            System.out.println(" \nConductor " + c + ": ");

            int distancia = 0,validos = 0, rechazados = 0, total = 0;
            float mayor = MIN, menor = MAX;
            float suma = 0.0f, promedio = 0.0f;


            for (int r = 1; r <= REGISTROS; r = r + 1) {
                
                do {
                    System.out.println("Ingrese la distancia del registro " + r + ": ");
                    distancia = sc.nextInt();
                    
                    if (distancia < MIN || distancia > MAX) {
                        rechazados++;
                        System.out.println("Distancia inválida. Deben estar entre " + MIN + " y " + MAX + ".");
                    }
                
                } while (distancia < MIN || distancia > MAX);
                validos++;
                suma = suma + distancia;
                
                if (distancia < menor) {
                    menor = distancia;
                } else if (distancia > mayor) {
                    mayor = distancia;
                }

                if (distancia == MAX) {
                    System.out.println("Distancia máxima permitida. ");
                }

                if (distancia >= CORTA) {
                    System.out.println("Cumple la distancia mínima del presupuesto. ");
                } else {
                    System.out.println("No alcanza la distancia mínima del presupuesto. ");
                }
                    
                if (distancia < CORTA) {
                    categoria = 1;
                } else if (distancia < MEDIA) {
                    categoria = 2;
                } else if (distancia >= MUY_LARGA) {
                    categoria = 4;
                } else {
                    categoria = 3;
                }

                switch (categoria) {
                case 1:
                    System.out.println("Distancia corta. \n");
                    break;
                case 2:
                    System.out.println("Distancia media. \n");
                    break;
                case 3:
                    System.out.println("Distancia larga. \n");
                    break;
                case 4:
                    System.out.println("Distancia muy larga. \n");
                    break;
                }
            } 
            promedio = suma / validos;
            total = validos + rechazados;

            System.out.println("INFORME DEL CONDUCTOR");
            System.out.println("Total procesado: " + total);
            System.out.println("Cantidad de registros válidos: " + validos);
            System.out.println("Cantidad de registros rechazados: " + rechazados);
            System.out.println("Promedio de saldos: " + promedio);
            System.out.println("Mayor valor: " + mayor);
            System.out.println("Menor valor: " + menor);   

            if (promedio >= MEDIA) {
            System.out.println("Clasificación final: Operación de transporte dentro del presupuesto.");
            } else {
                System.out.println("Clasificación final: Operación de transporte por debajo del presupuesto.");
            }
        }    
        sc.close();   
    }
}
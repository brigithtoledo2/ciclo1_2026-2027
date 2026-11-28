import java.util.Scanner;

public class Ejercicio420 {
    public static void main(String[] args) {
        int REGISTROS = 5;
        int MIN = 0;
        int MAX = 500;
        int REGULAR = 90;
        int BUENO = 175;
        int PERFECTO = 350;  
        int repartidores = 0, categoria = 0;
        Scanner sc = new Scanner(System.in);

        while (repartidores < 1) {
            System.out.println("Ingrese la cantidad de repartidores: ");
            repartidores = sc.nextInt();
            
            if (repartidores < 1) {
                System.out.println("Cantidad inválida. Coloque al menos 1 repartidor.");
            }
        }

        for (int i = 1; i <= repartidores; i++) {
            System.out.println(" \nRepartidor " + i + ": ");

            int paquetes = 0, validos = 0, rechazados = 0, total = 0;
            float mayor = MIN, menor = MAX;
            float suma = 0.0f, promedio = 0.0f;


            for (int r = 1; r <= REGISTROS; r = r + 1) {
                
                do {
                    System.out.println("Ingrese los paquetes entregados del registro " + r + ": ");
                    paquetes = sc.nextInt();
                    
                    if (paquetes < MIN || paquetes > MAX) {
                        rechazados++;
                        System.out.println("Valor inválido. Deben estar entre " + MIN + " y " + MAX + ".");
                    }
                
                } while (paquetes < MIN || paquetes > MAX);
                validos++;
                suma = suma + paquetes;
                
                if (paquetes < menor) {
                    menor = paquetes;
                } else if (paquetes > mayor) {
                    mayor = paquetes;
                }
                    
                if (paquetes == MIN) {
                    categoria = 1;
                } else if (paquetes < REGULAR) {
                    categoria = 2;
                } else if (paquetes <= BUENO) {
                    categoria = 3;
                } else if (paquetes >= PERFECTO) {
                    categoria = 5;
                } else {
                    categoria = 4;
                }

                switch (categoria) {
                case 1:
                    System.out.println("No se realizaron entregas. \n");
                    break;
                case 2:
                    System.out.println("Entregas deficientes. \n");
                    break;
                case 3:
                    System.out.println("Entregas regulares. \n");
                    break;
                case 4:
                    System.out.println("Entregas buenas. \n");
                    break;
                case 5:
                    System.out.println("Entregas perfectas. \n");
                    break;
                }
            } 
            promedio = suma / validos;
            total = validos + rechazados;

            System.out.println("INFORME DE LAS ENTREGAS");
            System.out.println("Total procesado: " + total);
            System.out.println("Registros válidos: " + validos);
            System.out.println("registros rechazados: " + rechazados);
            System.out.println("Promedio de los paquetes: " + promedio);
            System.out.println("Mayor valor: " + mayor);
            System.out.println("Menor valor: " + menor);   

            if (promedio >= BUENO) {
            System.out.println("Clasificación final: Organización perfecta.");
            } else if (promedio >= REGULAR) {
                System.out.println("Clasificación final: Organización regular.");   
            } else {
                System.out.println("Clasificación final: Organización deficiente.");
            }
        }    
        sc.close();   
    }
}

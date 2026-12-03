import java.util.Scanner;

public class Ejercicio421 {
    public static void main(String[] args) {
        int REGISTROS = 5;
        int MIN = 0;
        int MAX = 100;
        int DEFICIENTE = 50;
        int ACEPTABLE = 70;
        int SOBRESALIENTE = 90;
        int estudiantes = 0, categoria = 0;
        Scanner sc = new Scanner(System.in);

        while (estudiantes < 1) {
            System.out.println("Ingrese la cantidad de estudiantes: ");
            estudiantes = sc.nextInt();
            
            if (estudiantes < 1) {
                System.out.println("Cantidad inválida. Debe ser al menos 1 estudiante.");
            }
        }

        for (int e = 1; e <= estudiantes; e++) {
            System.out.println(" \nEstudiante " + e + ": ");

            int validos = 0, rechazados = 0, total = 0;
            float mayor = MIN, menor = MAX;
            float calificacion = 0.0f, suma = 0.0f, promedio = 0.0f;


            for (int r = 1; r <= REGISTROS; r = r + 1) {
                
                do {
                    System.out.println("Ingrese la calificación del registro " + r + ": ");
                    calificacion = sc.nextFloat();
                    
                    if (calificacion < MIN || calificacion > MAX) {
                        rechazados++;
                        System.out.println("Error: calificación inválida. Deben estar entre " + MIN + " y " + MAX + ".");
                    }
                
                } while (calificacion < MIN || calificacion > MAX);
                validos++;
                suma = suma + calificacion;
                
                if (calificacion < menor) {
                    menor = calificacion;
                } else if (calificacion > mayor) {
                    mayor = calificacion;
                }

                if (calificacion == MAX) {
                    System.out.println("¡Felicidades! tiene la mejor calificación. ");
                }
                    
                if (calificacion < DEFICIENTE) {
                    categoria = 1;
                } else if (calificacion <= ACEPTABLE) {
                    categoria = 2;
                } else if (calificacion >= SOBRESALIENTE) {
                    categoria = 4;
                } else {
                    categoria = 3;
                }

                switch (categoria) {
                case 1:
                    System.out.println("Necesita mejorar su rendimiento. \n");
                    break;
                case 2:
                    System.out.println("Rendimiento deficiente. \n");
                    break;
                case 3:
                    System.out.println("Rendimiento aceptable. \n");
                    break;
                case 4:
                    System.out.println("Rendimiento sobresaliente. \n");
                    break;
                }
            } 
            promedio = suma / validos;
            total = validos + rechazados;

            System.out.println("INFORME DE CALIFICACIONES");
            System.out.println("Total procesado: " + total);
            System.out.println("Registros válidos: " + validos);
            System.out.println("registros rechazados: " + rechazados);
            System.out.println("Promedio de las calificaciónes: " + promedio);
            System.out.println("Mayor valor: " + mayor);
            System.out.println("Menor valor: " + menor);   

            if (promedio >= ACEPTABLE) {
            System.out.println("Clasificación final: Tiene un rendimiento sobresaliente.");
            } else if (promedio >= DEFICIENTE) {
                System.out.println("Clasificación final: Tiene un rendimiento aceptable.");   
            } else {
                System.out.println("Clasificación final: Tiene un rendimiento muy malo.");
            }
        }    
        sc.close();   
    }
}

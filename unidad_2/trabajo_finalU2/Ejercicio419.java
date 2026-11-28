import java.util.Scanner;

public class Ejercicio419 {
    public static void main(String[] args) {
        int REGISTROS = 5;
        int MIN = 0;
        int MAX = 100;
        int INTERMEDIO = 60;
        int ALTO = 80;
        int EXCELENTE = 95;  
        int participantes = 0, categoria = 0;
        Scanner sc = new Scanner(System.in);

        while (participantes < 1) {
            System.out.println("Ingrese la cantidad de participantes: ");
            participantes = sc.nextInt();
            
            if (participantes < 1) {
                System.out.println("Cantidad inválida. Debe ser al menos 1 participante.");
            }
        }

        for (int p = 1; p <= participantes; p++) {
            System.out.println(" \nParticipante " + p + ": ");

            int validos = 0, rechazados = 0, total = 0;
            float mayor = MIN, menor = MAX;
            float puntos = 0.0f, suma = 0.0f, promedio = 0.0f;


            for (int r = 1; r <= REGISTROS; r = r + 1) {
                
                do {
                    System.out.println("Ingrese los puntos del registro " + r + ": ");
                    puntos = sc.nextFloat();
                    
                    if (puntos < MIN || puntos > MAX) {
                        rechazados++;
                        System.out.println("Puntos inválidos. Deben estar entre " + MIN + " y " + MAX + ".");
                    }
                
                } while (puntos < MIN || puntos > MAX);
                validos++;
                suma = suma + puntos;
                
                if (puntos < menor) {
                    menor = puntos;
                }
                if (puntos > mayor) {
                    mayor = puntos;
                }

                if (puntos == MAX) {
                    System.out.println("Puntaje perfecto.");
                }
                    
                if (puntos < INTERMEDIO) {
                    categoria = 1;
                } else if (puntos <= ALTO) {
                    categoria = 2;
                } else if (puntos >= EXCELENTE) {
                    categoria = 4;
                } else {
                    categoria = 3;
                }

                switch (categoria) {
                case 1:
                    System.out.println("Aprendizaje bajo. \n");
                    break;
                case 2:
                    System.out.println("Aprendizaje intermedio. \n");
                    break;
                case 3:
                    System.out.println("Aprendizaje alto. \n");
                    break;
                case 4:
                    System.out.println("Aprendizaje excelente. \n");
                    break;
                }
            } 
            promedio = suma / validos;
            total = validos + rechazados;

            System.out.println("INFORME DE EVALUACIONES");
            System.out.println("Total procesado: " + total);
            System.out.println("Cantidad de registros válidos: " + validos);
            System.out.println("Cantidad de registros rechazados: " + rechazados);
            System.out.println("Promedio de los puntos: " + promedio);
            System.out.println("Mayor valor: " + mayor);
            System.out.println("Menor valor: " + menor);   

            if (promedio >= INTERMEDIO) {
            System.out.println("Clasificación final: Tiene un aprendizaje satisfactorio.");
            } else {
                System.out.println("Clasificación final: Tiene un aprendizaje insuficiente.");
            }
        }    
        sc.close();   
    }
}

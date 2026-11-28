import java.util.Scanner;

public class Ejercicio417 {
    public static void main(String[] args) {
        int REGISTROS = 12;
        int MIN = 0;
        int MAX = 240;
        int NORMAL = 160;
        int EXTRA = 200;
        int CRITICO = 230;        
        int trabajadores = 0, horas = 0;
        int mayor = MIN, menor = MAX;
        int validos = 0, rechazados = 0, total = 0, categoria = 0;
        double suma = 0.0, promedio = 0.0;
        Scanner sc = new Scanner(System.in);

        while (trabajadores < 1) {
            System.out.println("Ingrese la cantidad de trabajadores: ");
            trabajadores = sc.nextInt();            
        }

        for (int t = 1; t <= trabajadores; t = t + 1) {
            System.out.println(" \nTrabajador " + t + ": ");

            for (int r = 1; r <= REGISTROS; r = r + 1) {
                
                do {
                    System.out.println("Ingrese las horas trabajadas del registro " + r + ": ");
                    horas = sc.nextInt();
                    
                    if (horas < MIN || horas > MAX) {
                        rechazados = rechazados + 1;
                        System.out.println("Horas inválidas. Deben estar entre " + MIN + " y " + MAX + ".");
                    }
                
                } while (horas < MIN || horas > MAX);
                validos = validos + 1;
                suma = suma + horas;
                
                if (horas > mayor) {
                    mayor = horas;
                }
                if (horas < menor) {
                    menor = horas;
                }
                    
                if (horas < NORMAL) {
                    categoria = 1;
                } else if (horas <= EXTRA) {
                    categoria = 2;
                } else if (horas >= CRITICO) {
                    categoria = 4;
                } else {
                    categoria = 3;
                }

                switch (categoria) {
                case 1:
                    System.out.println("Nivel bajo de horas trabajadas. \n");
                    break;
                case 2:
                    System.out.println("Nivel normal de horas trabajadas. \n");
                    break;
                case 3:
                    System.out.println("Nivel extra de horas trabajadas. \n");
                    break;
                case 4:
                    System.out.println("Nivel crítico de horas trabajadas. \n");
                    break;
                }
            }    
        }       

        promedio = suma / validos;
        total = validos + rechazados;

        System.out.println("INFORME DEL CONTROL DE ASISTENCIAS");
        System.out.println("Total procesado: " + total);
        System.out.println("Cantidad de registros válidos: " + validos);
        System.out.println("Cantidad de registros rechazados: " + rechazados);
        System.out.println("Promedio de horas trabajadas: " + promedio);
        System.out.println("Mayor valor: " + mayor);
        System.out.println("Menor valor: " + menor);

        if (promedio >= NORMAL) {
            System.out.println("Clasificación final: Asistencia adecuada.");
        } else {
            System.out.println("Clasificación final: Asistencia baja.");
        }

        sc.close();
    }
}
                
        
        